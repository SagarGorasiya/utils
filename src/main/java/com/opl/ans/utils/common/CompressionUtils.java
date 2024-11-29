package com.opl.ans.utils.common;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Convert;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

@Slf4j
@Component("CompressionUtils")
@Convert
public class CompressionUtils implements AttributeConverter<String, byte[]> {

    @Override
    public byte[] convertToDatabaseColumn(String data) {
        try {
            if (OPLUtils.isObjectNullOrEmpty(data))
                return null;
            return compress(data);
        } catch (Exception e) {
            log.error("Exception in convertToDatabaseColumn() for data ------------------> {} {}", data, e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public String convertToEntityAttribute(byte[] data) {
        try {
            if (OPLUtils.isObjectNullOrEmpty(data))
                return null;
            return decompress(data);
        } catch (Exception e) {
            log.error("Exception in convertToEntityAttribute() for data ------------------> {} {}", data, e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public static byte[] compress(String data) {
        try {
            // Convert input string to bytes
            byte[] input = data.getBytes(StandardCharsets.UTF_8);

            // Compress using Deflater
            Deflater deflater = new Deflater();
            deflater.setInput(input);
            deflater.finish();

            // Write compressed data to output stream
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            while (!deflater.finished()) {
                int count = deflater.deflate(buffer);
                outputStream.write(buffer, 0, count);
            }
            deflater.end();

            // Add the 4-byte uncompressed length at the beginning (MySQL's format)
            ByteArrayOutputStream finalOutput = new ByteArrayOutputStream();
            finalOutput.write(intToBytes(input.length)); // 4-byte length
            finalOutput.write(outputStream.toByteArray());

            return finalOutput.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String decompress(byte[] data) {
        try {
            if (data.length < 4) {
                return null;
            }

            // Decompress the remaining bytes
            Inflater inflater = new Inflater();
            inflater.setInput(data, 4, data.length - 4);

            byte[] outputBuffer = new byte[1024];
            int resultLength = inflater.inflate(outputBuffer);
            inflater.end();

            return new String(outputBuffer, 0, resultLength, StandardCharsets.UTF_8);
        } catch (DataFormatException e) {
            throw new RuntimeException(e);
        }
    }

    private static byte[] intToBytes(int value) {
        return new byte[]{
                (byte) (value & 0xFF),
                (byte) ((value >> 8) & 0xFF),
                (byte) ((value >> 16) & 0xFF),
                (byte) ((value >> 24) & 0xFF)
        };
    }
}

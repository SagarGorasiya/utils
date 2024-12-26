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
            
            try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                byte[] buffer = new byte[1024];
                while (!deflater.finished()) {
                    int count = deflater.deflate(buffer);
                    outputStream.write(buffer, 0, count);
                }
                deflater.end();

                // Add the 4-byte uncompressed length at the beginning (MySQL's format)
                try (ByteArrayOutputStream finalOutput = new ByteArrayOutputStream()) {
                    finalOutput.write(intToBytes(input.length)); // 4-byte length
                    finalOutput.write(outputStream.toByteArray());
                    return finalOutput.toByteArray();
                }
            }
            
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    
	public static String decompress(byte[] data) {
		try {
			if (data.length < 4) {
				return null;
			}

			Inflater inflater = new Inflater();
			inflater.setInput(data, 4, data.length - 4);

			try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
				byte[] buffer = new byte[1024];
				while (!inflater.finished()) {
					int count = inflater.inflate(buffer);
					outputStream.write(buffer, 0, count);
				}
				inflater.end();

				return outputStream.toString(StandardCharsets.UTF_8.name());
			} catch (Exception e) {
				throw new RuntimeException(e);
			}

		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public static byte[] not_working_compress(String data) {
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
	
	
    public static String not_working_decompress(byte[] data) {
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
//    
//    public static void main(String[] args) {
//    	String data = "{\"gstin\":\"24AAGFV5271N1ZP\",\"ret_period\":\"012018\",\"sup_details\":{\"osup_det\":{\"txval\":11737,\"iamt\":0,\"camt\":1056.5,\"samt\":1056.5,\"csamt\":0},\"osup_zero\":{\"txval\":0,\"iamt\":0,\"camt\":0,\"samt\":0,\"csamt\":0},\"osup_nil_exmp\":{\"txval\":0,\"iamt\":0,\"camt\":0,\"samt\":0,\"csamt\":0},\"isup_rev\":{\"txval\":0,\"iamt\":0,\"camt\":0,\"samt\":0,\"csamt\":0},\"osup_nongst\":{\"txval\":0,\"iamt\":0,\"camt\":0,\"samt\":0,\"csamt\":0}},\"intr_ltfee\":{\"intr_details\":{\"iamt\":0,\"camt\":0,\"samt\":0,\"csamt\":0},\"ltfee_details\":{\"iamt\":0,\"camt\":0,\"samt\":0,\"csamt\":0}},\"tx_pmt\":{\"tx_py\":[{\"tran_desc\":\"Other than Reverse Charge\",\"liab_ldg_id\":36307229,\"trans_typ\":30002,\"igst\":{\"tx\":0,\"intr\":0,\"fee\":0},\"cgst\":{\"tx\":0,\"intr\":0,\"fee\":0},\"sgst\":{\"tx\":0,\"intr\":0,\"fee\":0},\"cess\":{\"tx\":0,\"intr\":0,\"fee\":0}},{\"tran_desc\":\"Reverse Charge\",\"liab_ldg_id\":36307230,\"trans_typ\":30003,\"igst\":{\"tx\":0,\"intr\":0,\"fee\":0},\"cgst\":{\"tx\":0,\"intr\":0,\"fee\":0},\"sgst\":{\"tx\":0,\"intr\":0,\"fee\":0},\"cess\":{\"tx\":0,\"intr\":0,\"fee\":0}}],\"pdcash\":[{\"liab_ldg_id\":36307229,\"trans_typ\":30002,\"ipd\":0,\"cpd\":1057,\"spd\":1057,\"cspd\":0,\"i_intrpd\":0,\"c_intrpd\":0,\"s_intrpd\":0,\"cs_intrpd\":0,\"i_lfeepd\":0,\"c_lfeepd\":0,\"s_lfeepd\":0,\"cs_lfeepd\":0}]}}";
//		byte[] compress = compress(data);
//		
//		System.err.println(decompress(compress));
//	}

    private static byte[] intToBytes(int value) {
        return new byte[]{
                (byte) (value & 0xFF),
                (byte) ((value >> 8) & 0xFF),
                (byte) ((value >> 16) & 0xFF),
                (byte) ((value >> 24) & 0xFF)
        };
    }
}

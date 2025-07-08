package com.opl.ans.utils.encryption;

import com.opl.ans.utils.common.EnvironmentProperties;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;

public class ORACLEEncryption {

    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final String KEY = EnvironmentProperties.getValue(EnvironmentProperties.DATABASE_ENCRYPTION_KEY_ORACLE, true);

    public static String encrypt(String plainText) throws Exception {
        assert KEY != null;
        byte[] keyBytes = Arrays.copyOf(KEY.getBytes(StandardCharsets.US_ASCII), 16);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(keyBytes, ALGORITHM), new IvParameterSpec(keyBytes)); // NO SONAR
        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public static String decrypt(String encryptedText) throws Exception {
        assert KEY != null;
        byte[] keyBytes = Arrays.copyOf(KEY.getBytes(StandardCharsets.US_ASCII), 16);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(keyBytes, ALGORITHM), new IvParameterSpec(keyBytes)); // NO SONAR
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }
}

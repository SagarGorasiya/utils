package com.opl.ans.utils.encryption;

import com.opl.ans.utils.common.EnvironmentProperties;
import org.apache.commons.codec.binary.Hex;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class MYSQLEncryption {

    private static final String ALGORITHM = "AES";
    private static final String CHAR_ENCODING = "UTF-8";

    private static final String KEY = EnvironmentProperties.getValue(EnvironmentProperties.DATABASE_ENCRYPTION_KEY, true);

    public static String encrypt(String plainText) throws Exception {
        assert KEY != null;
        byte[] keyBytes = Arrays.copyOf(KEY.getBytes(StandardCharsets.US_ASCII), 16);
        SecretKey key = new SecretKeySpec(keyBytes, ALGORITHM);
        Cipher cipher = Cipher.getInstance(ALGORITHM); // NO SONAR
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] clearText = plainText.getBytes(CHAR_ENCODING);
        byte[] ciphertextBytes = cipher.doFinal(clearText);
        return new String(Hex.encodeHex(ciphertextBytes));
    }

    public static String decrypt(String encryptedText) throws Exception {
        assert KEY != null;
        byte[] keyBytes = Arrays.copyOf(KEY.getBytes(StandardCharsets.US_ASCII), 16);
        SecretKey key = new SecretKeySpec(keyBytes, ALGORITHM);
        Cipher cipher = Cipher.getInstance(ALGORITHM); // NO SONAR
        cipher.init(Cipher.DECRYPT_MODE, key);
        return new String(cipher.doFinal(Hex.decodeHex(encryptedText.toCharArray())));
    }
}

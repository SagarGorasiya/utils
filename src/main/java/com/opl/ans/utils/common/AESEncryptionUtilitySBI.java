/*******************************************************************************
 * Created By Hitesh Dharecha
 * Modified By Akshay Patel
 * Created Time Oct 19, 2016 | 12:02:00 PM
 *   
 * Copyright (c) 2016 Logiciel Solutions
 * All Rights Reserved.
 *  
 * This software is the confidential and proprietary information
 * of Logiciel Solutions.  Use of this software is governed
 * by the terms and conditions of the license statement and limited
 * warranty furnished with the software.
 *   
 * IN PARTICULAR, YOU WILL INDEMNIFY AND HOLD LOGICIEL SOLUTIONS,
 * ITS RELATED COMPANIES AND ITS SUPPLIERS, HARMLESS FROM AND
 * AGAINST ANY CLAIMS OR LIABILITIES ARISING OUT OF OR RESULTING
 * FROM THE USE, MODIFICATION, OR DISTRIBUTION OF PROGRAMS OR FILES
 * CREATED FROM, BASED ON, AND/OR DERIVED FROM THIS SOURCE CODE FILE.
 *  
 * Contributors:
 *     Hitesh Dharecha
 *******************************************************************************/
package com.opl.ans.utils.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AESEncryptionUtilitySBI {
	
	private static final Logger logger = LoggerFactory.getLogger(AESEncryptionUtilitySBI.class.getName());
	
	private static final String ALGORITHM = "AES";
	private static final String CHAR_ENCODING = "UTF-8";
	private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
	private static final byte[] IV = "09-05-2018 11:50".getBytes();
	private static SecretKeySpec skeySpec;
	private static IvParameterSpec ivspec;
	private static Cipher cipher;

	private AESEncryptionUtilitySBI() {
		// to hiding a data
	}
	
	static {
		try {
			skeySpec = new SecretKeySpec(generateKey(), ALGORITHM);
			ivspec = new IvParameterSpec(IV);
			cipher = Cipher.getInstance(TRANSFORMATION);
		} catch (Exception e) {
			logger.error("Error Msg-=======>" + e.getMessage());
		}
	}

    public static String encrypt(String plainText, boolean isUrl) throws Exception {
        cipher.init(Cipher.ENCRYPT_MODE, skeySpec, ivspec);
        byte[] plainTextbytes = plainText.getBytes(CHAR_ENCODING);
        byte[] encryptedBytes = cipher.doFinal(plainTextbytes);
        if (isUrl) {
            return Base64.getUrlEncoder().encodeToString(encryptedBytes);
        }
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

	public static String decrypt(String encryptedText,boolean isURL) throws Exception {
        byte[] cipheredBytes = null;
        if(isURL)		{
            cipheredBytes = Base64.getUrlDecoder().decode(encryptedText);
        }else{
            cipheredBytes = Base64.getDecoder().decode(encryptedText);
        }
		cipher.init(Cipher.DECRYPT_MODE, skeySpec, ivspec);
		byte[] decryptedBytes = cipher.doFinal(cipheredBytes);
		return new String(decryptedBytes, CHAR_ENCODING);
	}

	// Need to check with .NET API as below method added as per SBI Guidlines
	private static byte[] generateKey() {
		try {
			String hex = "26f1ac75f77c22ebc66e2359c13ea9955ebd5e2bd7fbe50e5b3ac2977a772302";
			byte[] bytes = new byte[hex.length() / 2];
			for (int i = 0; i < hex.length() / 2; i++) {
				bytes[i] = (byte) Integer.parseInt(hex.substring(i * 2, i * 2 + 2), 16);
			}
			return bytes;
		} catch (Exception e) {
			logger.error("generateKey() :: Exception :: "+e.getMessage());
		}
		return null;
	}
}
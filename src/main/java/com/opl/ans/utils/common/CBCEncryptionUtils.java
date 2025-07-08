package com.opl.ans.utils.common;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class CBCEncryptionUtils {
	private static final String ALGORITHM = "AES";
//	private static final String SECRET_KEY = "Ubx43_98a2$Cdsl#Ccrl@Api";
	private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
	public static String salt = "sfaUSER";

	public static String encrypt(String salt, String key) throws Exception {
		byte[] ivBytes = UUID.randomUUID().toString().replaceAll("-", "").substring(16).getBytes(StandardCharsets.UTF_8);
		Cipher cipher = Cipher.getInstance(TRANSFORMATION);
		cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(key.getBytes("UTF-8"), ALGORITHM),new IvParameterSpec(ivBytes));// NO SONAR

		byte[] iv = cipher.getIV();
		iv = (byte[]) iv.clone();
		String encryptedText = Base64.getEncoder().encodeToString(cipher.doFinal(salt.getBytes()));
		String mac = String.valueOf(HmacSHA256(Base64.getEncoder().encodeToString(iv) + encryptedText, key)).replace("-", "").toLowerCase();

		Map<String, Object> map = new HashMap<>();
		map.put("iv", Base64.getEncoder().encodeToString(iv));
		map.put("value", encryptedText);
		map.put("mac", mac);
		String json = MultipleJSONObjectHelper.getStringfromObject(map);
		json = Base64.getEncoder().encodeToString(json.getBytes());
		
		return json;
	}

	static byte[] HmacSHA256(String data, String key) {
		try {
			Mac sha256Hmac = Mac.getInstance("HmacSHA256");
			SecretKeySpec secretKey = new SecretKeySpec(key.getBytes("UTF-8"), "HmacSHA256");
			sha256Hmac.init(secretKey);
			byte[] hash = sha256Hmac.doFinal(data.getBytes());
			return hash;
		} catch (Exception e) {
			throw new RuntimeException("Error in HmacSHA256", e);
		}
	}

	public static String decrypt(String plainText, String key) throws Exception {
		byte[] base64Decoded = Base64.getDecoder().decode(plainText.getBytes());
		String base64DecodedStr = new String(base64Decoded);
		Map<String, Object> payload = MultipleJSONObjectHelper.getMapFromString(base64DecodedStr);
		byte[] iv = Base64.getDecoder().decode(String.valueOf(payload.get("iv")).getBytes());
		Cipher cipher = Cipher.getInstance(TRANSFORMATION);
		cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(key.getBytes("UTF-8"), ALGORITHM), new IvParameterSpec(iv));// NO SONAR
		byte[] buffer = Base64.getDecoder().decode(String.valueOf(payload.get("value")));
		byte[] decryptedBytes = cipher.doFinal(buffer);
		return new String(decryptedBytes);
	}

//	public static void main(String[] args) throws Exception {
//		String date = DateUtils.setDateFormat("ddMMyyyy", new Date());
//		System.out.println("date :: " + date);
//		String key = SECRET_KEY.concat(date);
//		String encryptRes = encrypt("sfaUSER", key);
//		System.out.println("encryptRes :: " + encryptRes);
//
//		String decryptRes = decrypt(encryptRes, key);
//		System.out.println("decryptRes :: " + decryptRes);
//	}

}

package com.opl.ans.utils.common;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.UUID;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import com.opl.ans.utils.encryption.MYSQLEncryption;
import jakarta.xml.bind.DatatypeConverter;

/**
 * @author sandip.bhetariya
 *
 */
public class AesGcmEncryptionUtils {
	private static final String ENCRYPT_ALGO = "AES/GCM/NoPadding";
	private static final int TAG_LENGTH_BIT = 128;
	private static final int IV_LENGTH_BYTE = 16;
	private static final int AES_KEY_BIT = 256;
	private static final String REQ_RES_ENC_DEC_KEY = "REQ_RES_ENC_DEC_KEY";

//	private static final String data = "{\"data\":\"{\\\"RESULT\\\":\\\"SUCCESS\\\",\\\"MESSAGE\\\":\\\"Data retrieved successfully.No of Records=1\\\",\\\"SEARCH_RESULTS\\\":{\\\"RECORDS\\\":[{\\\"COLUMNS\\\":[{\\\"NAME\\\":\\\"Membership Type\\\",\\\"VALUE\\\":\\\"ACP\\\"},{\\\"NAME\\\":\\\"Membership Id\\\",\\\"VALUE\\\":\\\"171302\\\"},{\\\"NAME\\\":\\\"DOB (dd/MMM/yyyy)\\\",\\\"VALUE\\\":\\\"1992-05-22 00:00:00.0\\\"},{\\\"NAME\\\":\\\"Membership Status\\\",\\\"VALUE\\\":\\\"Active\\\"},{\\\"NAME\\\":\\\"Current COP Status\\\",\\\"VALUE\\\":\\\"1\\\"},{\\\"NAME\\\":\\\"COP Type\\\",\\\"VALUE\\\":\\\"Full Time\\\"},{\\\"NAME\\\":\\\"Date from COP held(dd/MMM/yyyy)\\\",\\\"VALUE\\\":\\\"2016-04-01 00:00:00.0\\\"},{\\\"NAME\\\":\\\"Applicant Full Name\\\",\\\"VALUE\\\":\\\"HATIM ASGARALI BATTIWALA\\\"},{\\\"NAME\\\":\\\"Middle Name\\\",\\\"VALUE\\\":\\\"ASGARALI\\\"},{\\\"NAME\\\":\\\"Last Name\\\",\\\"VALUE\\\":\\\"BATTIWALA\\\"},{\\\"NAME\\\":\\\"Gender\\\",\\\"VALUE\\\":\\\"MALE\\\"},{\\\"NAME\\\":\\\"Professional Address Line 1\\\",\\\"VALUE\\\":\\\"103 RADHA APARTMENTS\\\"},{\\\"NAME\\\":\\\"Professional Address Line 2\\\",\\\"VALUE\\\":\\\"NEAR RADHE MANDIR\\\"},{\\\"NAME\\\":\\\"Professional Address Line 3\\\",\\\"VALUE\\\":\\\"WAGHAWADI CIRCLE BHAV NAGAR\\\"},{\\\"NAME\\\":\\\"Professional Address Line 4\\\",\\\"VALUE\\\":\\\"\\\"},{\\\"NAME\\\":\\\"Professional City\\\",\\\"VALUE\\\":\\\"BHAVNAGAR\\\"},{\\\"NAME\\\":\\\"Professional District\\\",\\\"VALUE\\\":\\\"GJX\\\"},{\\\"NAME\\\":\\\"Professional State\\\",\\\"VALUE\\\":\\\"GUJARAT\\\"},{\\\"NAME\\\":\\\"Professional Pin Code\\\",\\\"VALUE\\\":\\\"364001\\\"},{\\\"NAME\\\":\\\"Professional Country\\\",\\\"VALUE\\\":\\\"INDIA\\\"},{\\\"NAME\\\":\\\"Pan Card Number\\\",\\\"VALUE\\\":\\\"AZJPB1058R\\\"},{\\\"NAME\\\":\\\"Professional Email ID\\\",\\\"VALUE\\\":\\\"hatimbatti@gmail.com\\\"},{\\\"NAME\\\":\\\"Professional Mobile Number\\\",\\\"VALUE\\\":\\\"9898847752\\\"}],\\\"ID\\\":\\\"0\\\"}]}}\",\"message\":\"SUCCESS\",\"serverRequestId\":\"6759e64c-1\",\"status\":200}";
//	private static final String key = "Xa/Bc14y7+Y0wq2SFHAuovvsfvnW7PUkKncUstn9z7o="; // (OLD KEY) // CHANGE DATE: 17-12-2024
	private static final String ALGO_AES = "AES";
//    private static final String iV = "QuQm8kRPjdJKt3DrdQsDpA==";

	private static String decryptKey() {
		try {
			return MYSQLEncryption.decrypt(System.getenv(REQ_RES_ENC_DEC_KEY));
		} catch (Exception e) {
			return null;
		}
	}

	private static final Charset UTF_8 = StandardCharsets.UTF_8;

	public static byte[] encrypt(byte[] pText, SecretKey secret, byte[] iv) throws InvalidKeyException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		Cipher cipher = Cipher.getInstance(ENCRYPT_ALGO);
		cipher.init(Cipher.ENCRYPT_MODE, secret, new GCMParameterSpec(TAG_LENGTH_BIT, iv));
        return cipher.doFinal(pText);
	}

	public static String encryptNew(String plainText) throws InvalidKeyException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		String iv = UUID.randomUUID().toString().replaceAll("-", "").substring(16);
		SecretKey sKey = new SecretKeySpec(Base64.getDecoder().decode(decryptKey()), ALGO_AES);

		byte[] encData = (encrypt(plainText.getBytes(StandardCharsets.UTF_8), sKey, iv.getBytes()));
//		String encryptionRequestBody = Base64.getEncoder().encodeToString(encData);
		return Base64.getEncoder().encodeToString((Base64.getEncoder().encodeToString(encData) + "::" + iv).getBytes());
	}

//	public static String decryptNew(String encodedStr) throws InvalidKeyException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
//		String[] split = new String(Base64.getDecoder().decode(encodedStr)).split("::");
//		SecretKey sKey = new SecretKeySpec(Base64.getDecoder().decode(key), ALGO_AES);
//		return (decrypt(Base64.getDecoder().decode(split[0].getBytes()), sKey, split[1].getBytes()));
//	}

	public static String decryptNew(String encodedStr) throws InvalidKeyException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		try {
			/*
			 * invalid Base64 handle 
			 */
			Base64.getDecoder().decode(encodedStr.getBytes(StandardCharsets.UTF_8));
		} catch (IllegalArgumentException e) {
			return encodedStr;
		}

		String[] split = new String(Base64.getDecoder().decode(encodedStr.getBytes(StandardCharsets.UTF_8))).split("::");
		
		/*
		 * invalid Encrypt String handle 
		 */
		if(split.length != 2)
			return encodedStr;
		SecretKey sKey = new SecretKeySpec(Base64.getDecoder().decode(decryptKey()), ALGO_AES);
		return (decrypt(Base64.getDecoder().decode(split[0].getBytes()), sKey, split[1].getBytes()));
	}

	public static byte[] encryptWithPrefixIV(byte[] pText, SecretKey secret, byte[] iv)
			throws InvalidKeyException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		byte[] cipherText = encrypt(pText, secret, iv);
        return ByteBuffer.allocate(iv.length + cipherText.length).put(iv).put(cipherText).array();
	}

	public static String decrypt(byte[] cText, SecretKey secret, byte[] iv) throws InvalidKeyException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		Cipher cipher = Cipher.getInstance(ENCRYPT_ALGO);
		cipher.init(Cipher.DECRYPT_MODE, secret, new GCMParameterSpec(TAG_LENGTH_BIT, iv));
		byte[] plainText = cipher.doFinal(cText);
		return new String(plainText, UTF_8);
	}

	public static String decryptWithPrefixIV(byte[] cText, SecretKey secret) throws InvalidKeyException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		ByteBuffer bb = ByteBuffer.wrap(cText);
		byte[] iv = new byte[IV_LENGTH_BYTE];
		bb.get(iv);
		byte[] cipherText = new byte[bb.remaining()];
		bb.get(cipherText);
        return decrypt(cipherText, secret, iv);
	}

	public static byte[] getRandomNonce() {
		byte[] nonce = new byte[IV_LENGTH_BYTE];
		new SecureRandom().nextBytes(nonce);
		return nonce;
	}

	public static SecretKey getAESKey() throws NoSuchAlgorithmException {
		KeyGenerator keyGen = KeyGenerator.getInstance("AES");
		keyGen.init(AES_KEY_BIT, SecureRandom.getInstanceStrong());
		return keyGen.generateKey();
	}

	public static String decryptSecretKey(String data, String privatekeyPath)
			throws NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, InvalidKeyException, NoSuchProviderException, InvalidKeySpecException {
		byte[] encryptedData = Base64.getDecoder().decode(data);
		PrivateKey privateKey = getPrivatekey(privatekeyPath);
		Cipher cipher = Cipher.getInstance("RSA");
		cipher.init(Cipher.DECRYPT_MODE, privateKey);
		byte[] encryptedByte = cipher.doFinal(encryptedData);
		return new String(encryptedByte);
	}

	public static String decryptSecretKeyByPublicKey(String data, String publickeyPath)
			throws NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, InvalidKeyException, NoSuchProviderException, InvalidKeySpecException, CertificateException, IOException {
		byte[] encryptedData = Base64.getDecoder().decode(data);
		PublicKey publicKey = getPublicKey(publickeyPath);
		Cipher cipher = Cipher.getInstance("RSA");
		cipher.init(Cipher.DECRYPT_MODE, publicKey);
		byte[] decryptedByte = cipher.doFinal(encryptedData);
		return new String(decryptedByte);
	}

	public static String encryptSecretKey(String data, String publickeyPath)
			throws NoSuchAlgorithmException, InvalidKeySpecException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, CertificateException, IOException {
		byte[] plaintext = data.getBytes();
		PublicKey publicKey = getPublicKey(publickeyPath);
		Cipher cipher = Cipher.getInstance("RSA");
		cipher.init(Cipher.ENCRYPT_MODE, publicKey);
		byte[] encryptedByte = cipher.doFinal(plaintext);
		return Base64.getEncoder().encodeToString(encryptedByte);
	}

	public static String encryptSecretKeyByPrivateKey(String data, String privatekeyPath)
			throws NoSuchAlgorithmException, InvalidKeySpecException, InvalidKeyException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		byte[] plaintext = data.getBytes();
		PrivateKey privateKey = getPrivatekey(privatekeyPath);
		Cipher cipher = Cipher.getInstance("RSA");
		cipher.init(Cipher.ENCRYPT_MODE, privateKey);
		byte[] encryptedByte = cipher.doFinal(plaintext);
		return Base64.getEncoder().encodeToString(encryptedByte);
	}

	public static PrivateKey getPrivatekey(String key) throws NoSuchAlgorithmException, InvalidKeySpecException {
		PrivateKey privateKey = null;
		KeyFactory keyFactory = null;
		byte[] encoded = DatatypeConverter.parseBase64Binary(key);
		PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(encoded);
		keyFactory = KeyFactory.getInstance("RSA");
		privateKey = keyFactory.generatePrivate(keySpec);
		return privateKey;
	}

	public static PublicKey getPublicKey(String publickeyCert) throws CertificateException, IOException, NoSuchAlgorithmException, InvalidKeySpecException {
		KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(publickeyCert)));
	}

	public static void main(String[] args) throws InvalidKeyException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {

		String encData = AesGcmEncryptionUtils.encryptNew("""
					 This is developed by Sandip Bhetariya\
				  \s
					\
				®\
				""");
		System.out.println(encData);
		System.out.println("Dec Data : " + encData);
		String decData = AesGcmEncryptionUtils.decryptNew("UUJ6MTd0L1cvQTVxUjNEdTJWTmxmdzhVcGdwTWN5LzI0T1hNNFdxWWwzYnlOTFVSWWUyUTZmNFdYS3hTNEdyNm82bEQ5Zml1bGJwMkljOWtpL2xWMUMxS2tRcm1aTWRvYVA2RzB4OWU3K0lneHh6R2M0UkptSlkxcWNtaUVPMmhpY0FPRmwzK1hzMDdDald6RlQrVElwZ24vUGtsS1JSWVYvSmZ0Tlk3U3puZ2U1bC9KRnhoclplY3NEMUlYeTA1NkVpdmZCMTdLamtVNlhnRTRGTVFYK0hSZVp2TDFCalRTRXBzWXQ5aGFmbmJQNEtseCtERGFvRlY5N0dTVmVYalZJRUFyc0ZwNFZhQVBhUFBNelRPdDI1Y2QrckxvZ2RCM0o0RGllNWRRb3dVYkhlTDI0aEl1eGs3QUE1L0RGdjNVYzlVc1RkMHBNUFgvVi9VcFdXQ2xmUEQyTE9haWZOdlhwZndzMVExdDZ5Z3N2M29mUHdxd3I2QUswWDdsZGE0NzRwRUJIV0h0TVhoMW1Oejl0Tms3Wmg1R1JpMTVuYjFreC9yYjVzZ0krakJJOS9KbWRGdnkrb0ppRno2YXhGbEx0MXlyNWppVG44ZGFBNE5SSEx0QVQycEprb24zTU5HS1BGTDhiQ2RYdlVrMXJvNFJmUEhmekw2dEJUditqeUhoaGMxTHlUQURuUmdJODEyeHBydWpxYzU3QjJUTHFGdnRKSmh2WjVQV3pwd1BXRTlzbHBhc0pjUUd0dTN1UkJ1NjI5V05JckRxN1djV0EyQ2xFVHNnd0J1OXNWdTVIQ0xPMUVSOWRqY3IvdHI1djdRb3ZON2pNa3JyR3pnL3VqQm5EZWhTNFI5VXBhZG9DVmhHc2ozWUNsSUFVNFlmZ3d5cjNrMTNoTDFjaDQ2Q2Fjc3FpUksyY2xzYUNBWk1kS0thL2ZacGJxUzNxd3FrUVhXbngwWjZrbE9xWjVMR2U0ODBrS0oyZDFOYzRNZ2dRRG1VcXpoMHpUUnZXT0hDUWkrOHpha0tVVmZSMWd2Zlp2ZmpQcE5FSGY4Y0grTFJBTnphd2tQU0VkNGEzM3h6V3RwdEcrVXhQVmY4RGNJMThqVjJEb0w3d2Z5dTZsQjhVQUhXTnZOam13TzRXQjNZb05xa0pVVFZKMStTcmQwWnRTeTRBbmFSbWdoZlFwYUJCaEd6ZGRiN0NhdHMwWGExNG9Vb3BaaUVVc1Frb1BvTC9DTEQ0T0Q3OWtPWlUxOUFjUEllWFc5TWtCcStrTDRYTjlMeXhYKzRZL01GN0RYemIxa2NjWVNPR1pGK1VDVzRRL3JMV2hSWkVSYk1ZRGZXMVRteTlQN0xQdU92N0R5MVJBRDBPcDJjQ0tLVDJnY1I1akRiWVQ5UW9pUU5HcmZBRXVPaHZ2TEFyT2MwK0RQQ1BDUVlUSU1QME93YkVRS0JWRkVwazZzbjBCTS9TeGFjRzZOaGcyRUdZejVsMXBVS1RLZXNJa1dVV0xHdDdUc1N0S3ZocHArYXRlUzhMVFBHNlRNY2MvUGZ4SmxJSVBlVjJ5WFRKdmlTdTRWWnBEQ3BseUsvaGVoaGlzV1BmSExmaFROeVA4d2NIa3RtT21MQUtvMUo2L0hKYWx0T0NxbjkybFJvZWFDK1FYbE0rSmx3dENWSWliQjJkbUdJSFZqcVd4SUUyZkdWL1hsbld5OUxWTWRXdDVESDI4TlJwM2JJRTFRdXRPaHpJZUdibXNMUWc4S3ZBVm1XcXZsazJxL1RNNTNHWVRMdWRCUDNJYlNZaEJENitYekk2UE9NSUQ5SUd4eDBlYTFnN05tTUM1WFh1TzhsODZBQnhmTkRScTRYd3NKY0hESENLbnhNcGlxQmZqMnU5bU9EZEc1S1V6YndHT3I1a2NuSnZoUzI1TGVIcHNnQVZkRVVRQXRNalhZeXUzbnB3Q1BBNHM5aVRUSTNrNi9PbVlvSExIQXA2RlAxc21TNnZzRndSV3J4dmd0R2tkWUVUVktmRDRRaXdkYUcycnY1Y2ZnaWpsZjVLdVNmV3MrR281RGRvbjNrRXBnVUZhUFpCRmY3OHJDZTVtN3BQUkplY3VFNllRK2c4Qmt1Ykp4Z2VSM3JYc3E4bnRBQUlLREp3NkMwNklNcWMvdFhkaWZyL1NONDdWbDY2V2swWEZHNnNuanJJeVMwL0dTekhqZGYvRkkzek9kd2ZmWnFmYkN1c09xaVhKRW1BUDRzb1dyV2dLMjBybHRHdTlTaGNyVDA0TFQ3SVhxYkwzZG1IVGFXaWtzaGc1RDg5ZVl6TEs1cHVPcEsrK2VVcTBHZnEyQjkyVDcvYnR3S2JOcyt5dktMWmxqMTRaN3FZUk9GR1VoZFc0RXV6ZkVoNE5yT3d0amI2NWszUzdydjhFOVJVL3kyY3JWWlg4K3NJYmQzck1pUjArcmpueFZDS2V2OUJtazRGL0NNeThCK3U3RXpzVXZmTzNDaUM0N2NnVlVjVlpzajZhOVVFL3FtWjU0MjZIOUVVcFFqaERpRXpsNkRZMEIzZmZ3S2toL2dySmpZUTRsRU0zODlqVG1UdGVGTlBrbFNmV2xBL05aZFFTSlM0VldUVGh2cFV0d3poQlVKcGI5a3o5Wk9SYk5aQUYzd3RTN29GaThDNHByUll2WGJHb0JTUzhSNklXZVdTMjZmbTkxU0FUNUdUNjI5MkZWZ2pVbjVQYTFZdHRucmxNMVR3cVFjYWFnYU94Z3ZoTW5sLzhGbjFtYWpQVlNoNjRXUmxCTDQ0S3pYM0tBdVNpRFdhYjBrSEFwVjVRcEVYMWg1MmRuTGJZSFFKbjlDeDRRK2JtMUFmQmJiSjdjeTFZaFRIMThNS3pNVXQ1dUxTUWhraXRUQ2FIc0ZDNmNLTURzclBRazdFV2hRazl2MHpnblNNbDlKeEg0Y0F5UUZBS3JWMWg3cUd1ZW1lYXRsTGMrNkFFUTMxTnB6dEVYYVJXTFhmTHp6akxGalI1ZVdkUzg5dmtMYyt5T1kxTHduUEc4Y1hFeTBxMjBXSWFxaHozZml1aGp3a1pTZWY5Zm5FUnl6ZEpESWdoNFhzbkp2TFJWNUliRmlXdk5ic3ZNc3AxM05OTnJwYWNSVHJ3QWlpSElJWndDc1JmaGFFUHducmpMaHJHS3ZMNXNMek1UU0N1TzI2SmQ3VFZ0STlWSHVDN2kzcDFDaFhvS1Q3L1VsaHY3QkVoc2RIL2JJbFZlY1NFMVJBSzZKM1p4MnVwMjl5aWgxcW12bjlpbjA1YWdpSGo0NkwxMVVGNVEwbHNNM3p0MFBBVjZDcXdOOWQ3clZxcU8rRXk1RGZqMUk1czZEMFk1NHZ0Rk5SY2NRZnpldklZcDE1OTlqYkpMbThvK1NWVzU2RjJ6eWxaQjJFWDcxRTYrM0w3a1h0VEQzeEw2ck10ek5CcHUrZlNHTER4Q2tSWnBrRWZ5clhGeStFdVJPRlFNalJlZ3M4TnpnUnJ3ckVJenlteU1TMHZRR2ZQenlxMGJPMHp4a3A1T1lJSlQ1R2J3cHFYZUNJR3NSTWE4L2RtaWJVYUV5V0pTYkJTNkY3MURjV1BGQzlQVEEwL0htdXdwNlEzN2d1b3dlNkFqNVVoVjdvT1BjcDVLQkJRTisxWFFGLytiVStGaFB2YlVweXBmdmNEVG1DREpCcXU3ZU5Id2RERkkydnczeGw4RjBwYWhZRFgvRGxUcm9IYit2NTRxWURweHZJVllSQ1Q1QUhEZ21DVThhSzl0dlhxMDd4MittTEhzSWQ2SHZlZEZjM21jUUdKN0grTHZrMEo4d3pLUklLWmtwR081ZE15TnBFaUtESlNXelZ3cURjYmxuZ2laQ2VsY1NVeHNSU2ZVRW5xR01rQXE0ZzBTQ2Vsb28xNmNwNmkxWCtyTnJ4OERaMTZBL2V0bzNzaWxORGhRd3k2dkl0aGtvaXBybkNrOVpCT2RheTEwZk5DVWVkaEpiZUQ5NURzemMyaVgvdkg0cUxjT1RtMlZHUlBNT3BKazhweTFvMHRRclFZSHI5ZWpJRkw3VysvL0RBdVVnSHppSWV3VFoxeFVucFZhNG1xc1FaeWY4czdvZlVLTWtzYjR6bW1SRHViWno4dG5OREkyUnowdkk1cGY0a2ViVnpEWEJzMVM4VTh6U1o4M21aVmNicDRFSkVKcmNSWUljelpib09IQTdxWGQ0ZklwMmVhTDY0dU41ZVh1ZXl3QW9XaTJLYml2Y2kzRHR4WFhtMHJkZlp4SFM0eTdhd3oydkZOUDc2MlZTZzdLYTVHdjE5Z0d1WVRXWXJpS3M1VXhpNE8yNGc3cGV1Q3hZS0JjQUh4YWdkbFVoOXNJRFg5ekFMNUY2L0daU01mUzlyUTZxVjkyMXh0SWZ6MmpYR2FTYWFJVFBWd3JwQTF5ZUxNVGJmazdCLzIxNTNreEl0eDBYVzdDT29hQ3czTmVEenlqZjBEN1A3WDZ1dy8zOS9rNVJXUlRoMWd3eVB5R0wyTzdRR29YY2tqRVdvbHBjaVBBS3VidUFKTUpLeDJnWitQa3RZZHl6SW9mVE1NL0g2anZvZ1FSMloyaXpPRDVFRzMxcGE4RjFpR0YvOXZwU2owd0YvOTRmc0xVcTU1ZHFqQ2JtR0xMUmV5eVRTTks1dEYyNDFzeFoyVmtWK2xDYjFudDBJQXVkU2JGNm5EaVczaXdkQ3RBUXU3eGQyWG1POUYvMjN4S0d4TkNDcWRuR0FyamUrTXF0UXpTdXI4RUdjZnRBSmFRMjgvWFB0cHRJTlJTYllsTjRGS2Rla0NHMStiME5sbUZoZGkxSkZqdDZxNTlmeVZ1ZXpZYjZZZDlvMnpYV0lzeGExTTVhQk0zSTFDaXNWWjAyRkZpQ0NHUEZpKzRXaG9tbHJpVVRFQXF5aUttRzJ6czhQUkJ4OGhJQno4Q1VjdmI4VkVKU0RlL0o2SktzbU5Tc1R2Y0ZGeXJEUUk5YkU0Y3JmdkVaVGFpTmpjZExUb3BLaWpzeXBJYURWYXd0a1dzVXhUYUdZZU5iRnh1cEFWdU1sVDhoRlBmNUdTeFVhZysydUZ0ZTJ4QmNncDIwTWMrV0JIWThZK1dCRjRMTFk2dFJ3VGljaC9kanFUM1pYUXNvUnNxOXJCRXQvTXRNb3ZOOFQwSkNPSHoxeTdWdG05ajVXeTkxSy9RTXp2QVBTZWRZeTZhVlExSGJad0VvY3RwTzdubmdzdXFzZndtajVLUEhVMTV3Qi9lcXJDc0E2SUQyUWJlN0ZHN0pwalVxa3dhYjF4TS9yc1Y3MHlRd2hXTWhET2E5bzcxdzBSTnVuT0FnYXo2TlJ1ZkhBcVhZUFpMYXcwZlVLc2VpRmYrRWtzdURaTDMvWjlDWjM0WnVOeXA4M1dXV21RSnBkYk9CU1VHUmluUUt0L0wvNTgvbkpOemg4UGlGSGovQUFPVWJGODdzL3dEQlhDUmxqRHlDQnRTZTU0MGc1ZmZaZFpqVm9ubjN0VlE5WExJNTAwR2ZaUkovNktYc3dzRUdWSHBxUC85S1NUbWVqdjU3Y1FUWC9NL0Y2aHpWcXJRbUd6Y1J3WG02L215TmVhckZ2T3FJbVllbFZ5YTl0WFB1cDdaWEtSNk1LZU81R3BhODhQcVdLcWNVQkl2ZlE5VkpqWlhLYzFHTFZ3MHV0Y1BmM05mTlFzR1Y0RTJ4WHlLRTNFMllaSGlwUzdLSVcxQTBYc2s5RWFaYUhJWkJuWnJLZmtiZWo4NmYzUDFzOHQ2QUF0SXdkM1l4cmh5bVZxa1E2V1pIa2MrWnRjc09NazljeEJNeTRUaUN5NTQ3bnB1NGYwU2pES0Y1OEVjQklPbVVDRld2SUUzSTdOa3FYbEVFUVJsQ3FXeHVQbEZ1MDhtTzBCd0dYQzJxdTBpL0Y1WXZXRDdLU0FvZ3ZrNXBXMC8zaEJsam5qQkwyN1ZQSzJjekJ6UlBhY3dqL3ZDYjg2OEI5MmtlSlA5SFJHSGpDQVpPU1dGNmZoTUNHY0lKdFQ1Wm9lT3dnMmZibnlaUVErOS9XYjdiczJrczU5M29Tdkh0OGI4OGdkdkRpTWNNa1JPOEJ1ZitXZWhNRi9PS0VVOXBBQjdkaURZOUJGQ0xMSTBhRmFibmhsWE40Mmx0bnpmVTE1dERNcVN1RGlaOGQzT3E4eEVmcm1MekFrdlFLY01kNzUyams3QkdhMnpXTUlmcFhvQTM0V1I4NVltWEEybVNkRVF5TVoycmk1U00wemgya1RnWi83NWtYb3RpWUlyNVVNc0FTdmxmVlRuOGZTVStoTlU1NitBeVVvZ0xHRzI4WGdIM2lVU3BrMjlidlRKZis0K0k0cEQ1RTVMNHpxV0J0cWs4MGZoR2o2dnkwZmZ3OGduYVdKUGd4ejBJYTVZejYyM2tkakpZRkxjZysyc3dWOGVtMkpYYjdLazllT0tjcmFCTTRnUXdJbVpTMGFNd3BmRjJKN0VJb1JVWVV6RlBWZ091S1ZMQmRBU1hZWG0xSXpLaCtoZGUzZUZLSVVsY01YWVprb1drczB6MGswcjZOOXErY3pCUzQxQ25IZVdqQ1l1K3pBbmJYY0xGMDg2RGdoQkhqNHRTK0ZaaCtOaURVdVVMaDZjTHRRNHRxeFFwNmR6UU1YYXRCZUdVQlc5aVh1azVoaTlrMHpVbWdMQm1RUFBQZjRVUUFmUGx4ZmFGN3lhN3cvWG1SL2pvbDhvaTBYT2N5KzFrVDJlViszVHc5b254eE9hMkZ0bDhKS3NZVy92TGdsSjd6NkxKRkFhR3pNbTJGV2h0dy84aDE3WVovOVZUZGVvWVFoSkVDQUdsVCtxVGdQbkNzTm9DRk43RjhtR2N0Qkh6MktnemZ1SzlEc3dpazN5Ly9leHo3V1d6UnpKSDZCbGdJV01XT1oxb20wMTczaGNieUdoeFBiZjQ0bnE5NVorMEQvcXVWZGQxUWIrQ1ZkSndCM0xiSnU3UE9tN2ZuM090dVQrNmk0elozOHRDbnNZZDFiSGtoekJNb1pNN0czQUtVSFdiV1ltNmI5NnNDL2dJRkZwYUs0eUgxcTlFWEZBdUlCSXpPZHJVdzRZN3dNSmNaeEhBVVdkOWVQak1mZk1LVFZ6aFhnT3M0dzd6U2ttcWdwQUZBYTN1TTNXQjdwdjhsRkdUa25CRnJWVk5RL05CaTUrV3E0S2JCM3g4cVM0T052WmltYzBBbXRNZGFPWUdMTm9qY25CN2RwSWVLaFFtNFlWTWNEM0dCZmxIdUY4NXovdEw4RlMrckhmTlN6RFJSSlZCaWxaT0NaRnJnK291WEtZeVQ4blBSMXdzU2J4OVVlL1BBMVNoNHMwOFFmR2NEaGpwUkEvWm5XYzVQNEJyMXc0NkIyV2EzemFGS0RBNzhrQUovNGxoMzJQMHdyVjQvY3krY2dFenIwci9oRjQ2ZWI2WnJ3T3lkWjFhSkVwYXg0a1RoeTlCeGxYbHA2cS9QQVZOU0kwd0p4bi9LbFVSSW9CNk5QRUprb21xcTR0aCtVNHpzQ3lYWnBpck1UOWxrVVR6Y2hYa2hoYmVQamNLZVNZSGdSS1NHN2ozNDMrT1hKczU4T3hQTERyeGQzNldKUEhzdHVSUmlkcnV6QzJwQThLQ0pIWWtNZ1NESVZ6Z1drSnQ4V1J5ZWpzcmU4Nm1hTkFQejdkY05uVnBHdnpIUjZxYVpSNVE0Sjg3L2tGdFZiSmF6dWZrQVRhbmtQSlpUQm1BN25pT2VSa1NYb0p5NXd3a2dmWmVTN0xVQXAxL0l0YmdUTzczMFBXOUt3ZkpDZDIvd2JWVHRodUd1UXZWT3dBd1NQMmsyenhreVFuMU9xQnRDVGhlWXI1clJQekQ4RkE5MC92SWRmS3h0bXlJR1NMTmo3OVk0b21uZEtwT3BqZDFqK3hXY3FWY3o0ZzNseXdoMUpPTUV4TXNQa1I4SG9qNFpxZkl2Z2pQR2JLSzVmTk5PTnA1dFo4UVIyUWU3OEpkOTM4OU8vbHlyMGxEaHhtVjBkbTdoeU1MYWFzMGdtaVlYV2tmSUtxekdDdklWdWtNR1crYkd0V0ppQ3FlemdnOWI3ZmVDRkZnV2xvcGFWZktTWjlZRGd1UTlvdVdlN1NoaDdBL0xjeWxtL3diQ2xoTHQzYUFPR3JhWENVQ1liRXEwUFNsSkUvS3d6UDRyM1dSc2hoM2VPTDRyL0xTSlNLSTlROERnQmFtODZKbjU0VzM5bjdKdk1mZGVGamxidXFFZktRU1lrVE9zc04zcmozcDVGd3M4TGFlTHcxQ2tLV0NYMnFhdnFKRndxazViWDRhQXhEeG8yT0ZKWkFUNnAvYWR2V2dmTHBEY1c4bmtDWUlUdWxXWm9KVnBNQTUwNzVjZTdvQ1kzdTY3RHlKZ2xmRzNyVDFNL3JVY0VXRm81UWJxN3JsMnpqTlllakgzQUl0amZycEZSbEwrRGNJOWlBeDF3Z0dCVCtwcFBFS1BydVlnWjNqRXAvRURFZEs5YnpJckwzaG92WjJoeW9VeXM0WkdlSi90U3lrT2R6Mzc1VTBJdTF2a3M3M1cxL25ZUEpieWNmc0N4SzB5V0JlZVpuUlZ4SjZzWEcwL2VXL0t1VzVnbnlIS2xXeUJMQ0l4RkNjaHZpUVcwSEhLUlhISjVRTFRCNTV0dm8wSVFOUldYeWpFNk5FK1lhc1lxQnhPck5NVGtQUXJ2cWpmS2pTK0dza1BZQTJrcVZ0SFhRWDdwMkRhR2Q5bU9meklFQ0hMTUM4Rm1tSHVoSDExNjk1QkN4UTBIQ1dWZUtMRDhHVmFLVWo0cHZJSGxXZUFlZmR1MklMSFVvTWpSNElZTWtscnNPZkRVSTRjN2Q5THhoOHYrOStaYjNIaEtTT0l5VWZDWG9ZWFVPMWFXcVVFcFlzNFdGVVY5cW0xVEZtRVpsaFJpRDk2TDFCQWpVcFlLRklucU9ZU1UwYmNIL0tyL3lBbVpwMHI5dCs1ZEtSak0xWEpncW0zcEtRUmNod2ZvcjJMNDFMM0xXMEZOWktaTDJ3U3NhRmo2N01LQjk2M1gzeWZ6TWRRRUZaU0RmRXBpQUNBN1lPR3d2eCsvVngwTjJNKzBrWXlyWFVCczhUU3FobHd1eE9ybkpKeEp1VC9VSk4wbVlUeTRqNU41c2pyRU0xeGlJUU1PczJBdGRWaUtkM3c0cVdVTDI1NUlRRElhUU40bWErODhzTTVJdmtxbG1mcXd3ei9OSUg3T0tDYUo5Vjh1cFhEVGo2TWRhTnRKZWcwMFB5MkJuMnZqbGdsQTdDN0JnRUNzY3k5VkZCd0s3L0xYRGd1azdGWW9PTE1sODdLaGhyTFNOaitkVngvK3RpZ3N4RUNFQmFvaEE5cG9jOXk4ZVZGb2RDT3hra1ppMTNKRWx2eEhJUzBqV1lFdnAwTjBQWGFhZDJtaEdySnBFL3BiSGovL2dRaUxKKy9WY3NCRkV2d0V6UGFJdU1SaDlzM0FlVGtSMDRLTDltNjNZcDhueTdWM3FJT0dkOFBMVDRiTnJDcFFWdWVKMkI2WWg1SDhhc0haTzk3c1FkcFducHVQZW1JOTJjYTFNYlB6TTdFaGN3UEw4Zys5d1RzdjFxblZDVW9mYzF6bkxyOVljejVuVWRrZ2RnOVpjOEppOHQvN2M4S2s2WnJIc1dNZGtRMzA3RU5lWWZ6WWF6YWkyV25lWHZBb1hnRFpzQ2JTQjJ1bzNPVlAxd1VLU1ZpOVRVVlRURjM3ZWtLV3RNMTJlSzdNVTljQ1F2WklacW5ad0lMbVpycEVqY1V1b2tOV1VVWlpFUGRybEozM2puWlkzS3hjR0Nuek9wdklIUFRKZjhRY3kvL2l4ejRwYjdNMjNEbWxCT09FVDZxUEtDcHRQc1NmQkp0aWdWMHBWSFp6Nno4VGIvQXdDNk1CcFE3a254aVVxRXFONDhDcG95U2kza2o3MGdpM1FicVhjV2JSa2x1UzNGS0lQQkxRL2g2VHBuc1I5VkFrdC9KNGxNUzZaajMxcVd0S1VqdzFWdTliRmozak9peXBnVEtXMnVVaXpmQjBzNnpnZXM4K2U0RStIQTJwNlFzcVdzaFo0cmZRbzUrV3ZnUGlHUGtsR0tFd2ZIeHJ0eEVFR0libXNPVERTeHNrRTBMQnNLdDhtWEVYOWlQUTMwNmE5S0xrZGlwczZlYTFjekJGbm5sQVJNeThhd282Q1A2S1hZRVpKajhYNFJJQm4wNlZITS93OEJ6QjRocFl1NlpGVWkxd3JXaUFrR2hMa05VTVBqb3pSVXBpc2U5RHVVUHA5NUpXNWE2dUg2TVlxdldENEhkRStkQ3pzNUNpTFJBTVU3a2Z5eWtkTmZoZDV5WGRveHFTUDVVUnJuWnVXVlQyMitPSVl2K3YvU2d3WWtNTjFKdWRmRUM4SVpTaTlSMTgzajlPZ0ZhdmtiT0lPd2liSGdMZGs1aVcvdEJsRVVvZkd3cnRBUUtBMnBMTUttVmpFTjNYcHp5bi8zcks2NFNiVGVodFpXS0VkWVU5bGxuNjJMY1VGczhjc2tONUFJbVdmRnVGMmo1MWkwM2E4TmhHMk1CZVJBMVhQU0tGQmd5Q2RxQ2xNakxzM25SZ3hOKzg1bHNaM1JrSFBUdTlMdjlsTkc3c1dqVitnanhLTitDcURQM3drb0lJR3R2dDhITWp5azRWOVorR0VrYSt0ZU56YmVhZjlDZjVFSWx4L0xVS28xb3JtZ0RCMjBXRjA4T1FhOXlqSFhCNGQ2QzR5YlZWZHBrM2hLOExRRXlCSTVSYWo0SXA1bFRPYnQxUGU0VnlVZ2VNNkQ2QU4rbTJ6U3dpOWVGUmxPdXlyTFRrRFR3MlJpVDI3OUJZU0FzNGt2MUVNSkpJc1p0LzFzOURWY2hBWDNpcmhLYzN6ZUhtczd1VCtBSXdxcHRmQ3BaYXdGUUkyZnYxZlBvdlQwdXp0SklaL2R5dmY4d2s2ZVFQNis4bVlBZ3laUkplT2JJTUh1N08vSkpFT0h2cmlvMDFXbFJLd2RCYkplUU9STVJYRnZyOUNCSlVLa1dSRFJMZkY2OGx2THhrcGMzbkJCZWpQTG8zNVppY2plVnRzaFlLMUNjNVpiV1NhZmw0UnVOU1JkQjVab29CWFh4YStMWHdCOHB0ZG9wY2hSVHlmQmVZZVlhWENFeUhkbnJwZXovZzJSWCtJY2ZLL1M4ZWJvdlFkeXRpVGFKM2JtREtmcG9lczJjMXY1ajZhQ2REaW50NmhYSE12RkNTSGFjVzJLaXRRWkNnZ053N21adEdjelBHd0t2d1dKR3VmM1ZYSi9qdWhnZ01vNU5XL3I4SzZMWUFxRDluenNYWDNRMW9HZUFqUGp5eHgvQXNPcGducVF1Z1VNNHBTeGNhNDBqV3IwdnJjc0dyZG03N3I1V3hJM0svNEUzLzV6cG55N2FkWFVWWXgwUXRkK0FjRDc4dUduSUtWcW1vNVJWb2tlODBhRWZNckluNU5WUUlrMTJhRUhrcU9NaGV3S0xyRy9sVUF0WVIvbHVCZVB4VlZVQ1FCQmRrUUVqQXJBYzVycmNmMlpJQzlFN2h2Q3VpSVhCOERJUFh0a2dyZFlzbFd3bDhaREdvUHhheG5NV1Z4NnVhajNwUXhGaUVsZnJxRll6VmNQQWtYekRZY1k2RExPdWF6eHdFQ2Y2d1BrN3F6dEdDUUg0cmNpUS92QzRxWGpXSlloQW03NXZrd09QMFE5VkpNRzFCYUlsRmtuRHRMSURFZWhOK3V3TEt0Sks2WFBqbGw0Wjd4TllsbTFXTjNRS1grMkFiUy8ySFg4bEJxL1U1TTlTY243TzZzc3kvMTVQYUdBaWhyeTlJMTRqb1dtTk1jcmh0eGtZYWVkUGgrdjVBZHo0dmZQTXEzT3FselV3K3pITy9CRUhWSythdWJvYlpseFB4V1dTaVpHSGVOMnk1UFVCWjdHZUVoQW5jT2ZZVVFHQkcrOWpJdnhKb3FYSTN3SWxUcm52dGc1NDRROWVrcUdQUitFWXU2TXAxOXlVZUxSa0pHcVZla1VQd0NaaGduUzdzWmRxY2lsS05BanRmUW5YOENQd1FseFMyd0RJNDQ1UXFYS2FHMHhydXFMdUJlYm1nVTlvV0dabEdiNVlkYk9IQnp2V09xQmJJeTUwS2xVZWZtYU9GVnhHM3pNekxyNU1QTnlBRmVNTkNrVVEzbFkzQktqNjdQQ2tCc3pBTVY3ejcwUG9CT3YvMGY5cktXTTR1K2hVS1B0OTVVVC9Ddm9zdFJCdDUzT3BmSCtvaXU0NFNVbzNPZjZJNHR2RGFFNk5qQ29yWVFVcThLV2VCQ0FTTTZGYlQ4SVIxYmJxTW93bnF6dEUrOXVzb1AzNTJnNGoyMTNNZ0NsVC8wT0VsTGEwZ1RJenhVWm5CcVF0d0lOZTNOQUVObDhwb2krZlRWYlMvWS93WW1tKzh6WjN0RzIrc3N0Y1hJTURhc3hUQXlpRTM3eHVsQk1xeC8rcFZCdnBmbFA1bVlERWdEM0F1N3MwRVNPdjNycmU5akpmbyt0UGNJN0hPdG5OM3JLTndWcEQ5c1JjTEdnWEEvdjVkeitRaTArMlZwVW5mTU5QNDYxdEd6Z21rZDUvc2lJQTdrNFBobW5NemE0ZU1uTENmNHBoMkw2djZRVzBZWWRTbytOSnF2NDZCaDEzd1RSRTBENFRMeXNFRis2cVVUaHpMMmlOQmgwTVo4TjJKbnljZU1haE0zSFZhYzZDWUhLaVZPQXpwZHpoMkg0TCtZK0llZU9VdVl1R0RiVUtvRkdjbHZUcjV0NDZDN05lRXpQcWZKcnNRY2owOEpLNTVMTGlDTnBLcTNBazY1U0FWSkV1d0h0eE9XdnhISEc2S2hMOWxzVnd1T0FBMTV3NHFhOGhOL2pJMlZHdmtNU0ZPZW1PRDdlODhFdUZiOTdZdHcwSnUxTDkrRnBUZUpuSkhvaU4xR2pZRmo4ZHpSZG84YXdac2lvRFZhSk5ZL3NzaEsrU0owNTk5NWR0NEhWK1VndHFLTkF0Mit0Mnp3amxZTHg2UE5EV3FXZURac2Z0b3BqNHVrT3FUbFJublRkaiswVUl3N2tIMktQYnhMZnUrdG43R0hqWlZLVUFSNjI3YWdVQWhkZjBocHZ3V2pkNk9MSXNRYldqRXMzQzR5UGFYakR5MDFUMzdLN1pDY09vekhWSGphYlg4NVFtZGVWS2E3OUtDZUJoSTNHZEcrNEpweERMWVI5TlBhcDNjc0d1NUdrQkx2VzM3MXp1a2tsaDFpY2p2RG9nUWRKM1NYaTlhVmxpcmZ1WmRneUJBQkdPWms0aU0vZm96cFhzakZpZEN3c3BEQnlaMCtROGludXFBUTRPQXRQN1VUSS9HMllUNGN0MkFvQjc5WHhxQ1JmQUM2NnF2KzI1MDNucWcvbVNTWHFhbjd4dEorSXg5Y1gvR3ZMTHdqS3pDMlZ3eVViUGNEbTVoUFFDVXByRk9FQ2JOekFtOUd4dFdzaGhRSkEza1ZsSi84SkZJVFI4clE5K0l0K21kR1VmbmJjcGk5R2o2YmdDQ0VaNXRYTVk3QmhSbnprdG9LTXl2bUM2MFdZZ3d5cnEzTVR4OWhzT3NBV1U0YWo0NnF5Ty9uL1BielE4bVhZUWxZN0Y0UDlNWlpsMFd2Y0JILzNjOGNzZHJRcFhKZHNrd0k5UnRSdEFFbkEzTjFWb0VPUmVUa3Fnd0NYZFJJVzYvdG9XeWhWQy9DaTh4OVVnbjdRS2ZlTnBwcUhGWmlXb0R1cTkybTE5K1Y1QzlGVFhUWUtVckJwWGgzZUZ4LytCV2hESThXNnJDd0ZaVlpYTnNkN0d1OHVRaW9MekVqYU50bU1SdEsySmZZK00ycFZkTHEvQnV5bUcyVms1bDNuaTVVZzI3UXFXL2V0bzBvZmpOYUpMV1BoeVZMSGZpTXZKbHJwclR0bm8wcEpJTFgxMW9wLzFNMFFUeDVYVEdKWlU1MTF3OGhoYWhiSlRDMHdwWmpEYmxxV0xYRlF5enkxdFNKbHkyTWJ0Szhwd0h5Z2duSlhSVmFRT21VODdoL3Zwc0p4V0VzQlJqWE5kSmttNW5RcHlMTnpiY3lNenFRSWNGbGpvSFl3VVkwMXpUd2tnSVlhNzVyVnZ5QTNCS1MwYy9kUk5nOFk0bU4rdG1MWmNmQWFxWlZVdS9QSFZZcmozWnp4Um5QeTRKb1ZjZHZmbHpDSnpQUnZjR3ZFa056am9za3JQS1JGU3lDRUh1NTBWVmtnUWxzbkdOWVF5ZENZRDU2Z0I2elRYZWpnVnlqQVZCUUllNUJKRGp0QVhQcGM3ZXdYUjNIQmlEcWw5UmhFQ0JFU2ZSZWhkUHUxVWhKTXpQV2d0RHQrYU9OenlESEFsOXlPeHc0RUdaNVVEaG5XYlVHOFpsbU5pRFpYdTBjalFqTFI2VklqMkFBTzJzVE16Z1JXbW83OFFHc0VlMGM5b2pGQ0lXd3pIM1lZYmFOTnQ4dEZIYU9WTlRBdDNjRTJLZGhwWmVFY2NySXFzVXlnRGQ4OFdndy9OWThwd1VNRWxOay80cWx0clRWT3VMam5CTEVhY3RyWXorZnRnaUVpMkxlR05YZ1ZZcW8yRkVWYnR3UXNncGpWY1p6SmlBeFVEcmVFNERqUTBwTElRYnBvR25BWWh6TGVoWU1XU2xjdElMTzdkNE5sQ0U1UlgvWDhUVGx6M2pTZWxiQm5rQ0F1L2RPN0pENXB3RDlpakJncENqT3ljZldHT0lOQ0dXV01lZWpNNzEva1hkRGlRd0VLcUlhSlhrQ0pFZUVoRUMrMUxLVEVmWTRMaHhVQXJIWjNKZnFhWE05OU1rdUU1cFNWU2QrdElzR3BqZHN2aDM3K1ptSnB2bWlQc29CZ251dDBXRjI4SVBrNFhDRUV2Rktla01rWjdDMDhNblZ1eW5KR1N3QUZWeTY2VnVmN3Y0SlJ1bDV6aTBZWFZna3lvaHF2THoyaGd4SXRXWm9Db2dkZHFoZ2lYMnhKVmE1UXFETGpkb1hUdk8rYmQ4aGY3UkNDYVBMc0h1TnVHZk1paWhBZGVvWGFkY2wvUnlRK1M4VkdWU1gzNkM4MW1JWkpjTW1WK2JQNFZmK3ZnQWZFVzluakRaZnNEVlR0cklxcFhOUEYwYWhlWVIxTnZBR3gyV2pmclljMlJhQnFIak1ueTFqaVhkbndKSVZoTjYrak1mT0puallWR1Z1RlFxWVYwVEZKMGhKYkV6V2hFelpjZUU2R0lHTlovR0YvZk1xUzhGb0dLdVlxbVRPSmkyOW1MQlpCT3dHUHJXbnZyUzZUVGtXS3hLZmczMjB6RzAvT1RFMnZOQm1ZQUZiOGkvb1M1WU8rSy9HbU9HaWQybGtqQlJuSkdsRnpDalVRK0dBVUl5TjUxbWl1dHM3TnF1MVVVWmZadmVZRVdpNGJ6d1U0aHVtS3U1UmFmSkIvaThkNWVlOWpSeFQ1bmpyNEhTaXZyMFJkVktOczlzOXp3K0hnMVZ4a1RIVzd4a3JrcEsvWDc2N2NXcC96Z2pCK0hzdU9PeXcyL2VyY0Z5Z081RmVma1lnR0VHNmwyV0RWMW9HWTF1Y05UWE5WL3k2dTk1alRHdHhQU1RFRmkrR0VUZnZ6eEZzOHJ3SktDTGtVSXdZcHRBUXVCWGVGdHhLSk50QWNxSFQzbFdZbG5HbXhxcUs4RWsxNU1XbXREbVVRQndqWlUxRDBEZ3B4bVd5NGxJaWRCVkwyRlMwSzJPL2c5b1dSZzRjT3dvYlBOb1dNQWZpY3kyeEljT1gxWld5aHUwR2t0ZWVGbGE0SWx3STFwOTl6L0FSSEpUN3M4SytVRFl3aXVLU0hNaWJReFNXT2t1alRoZFVXOGFFYUlmd3BtVTJrYkdXS05EaDVEL3VpcUdtbnNjajR1SjloaVBJUVp2a1BrK3VXVnQrTHdOSkcxWUJJYlhNUTgwYkZCTW1TTTVNNHpIcGlUSmFuaTBjZ2llQWdkV2tPcWJTU0JGY09GNE1kS1dwZWNqYlIrNXFFcTI1ZWRYdTlRcXluQWlYd3ArUEpvYUpaY0N3RnVQdjcrYWVGZm1vRHdVRVBTM1RRT1ZnWGs3ODdKeVUxWThGd3BRU0UwWC80WllJRmNzWGpub2hXbXNxaDZGZE9waVFqaW80NlFWWFRqd2VjMHhReTBjaVBRWGhobmZHZjlsU01pMWlMOHNmOCtBcEYyQzFEVCtabWFyNlJad3grejJKcUMwd1lxQXJEd1ZIdCtBMjk4NDZXbWYrYkpUUWtyNnEwWVlOeWlCQnBqU1o3S1hwMVhZblZOUGc0dlFxYTcyUVlCQUNzZnJrMDRadzd1U0pNOWhBQWhEWnNjYUY1MzFuRUd2czVCVUFuNVkzcDhIWEZSbnExUEJYUldmWTRMdjFtUUdZcjlLWmE3V3pzMXFQdXhjRW5kRHN1cXQzZkFNVDg5TDRxT0RER0k4N0VFeTQ0cjUzYlJkQjVJTGFRUUFnWnl3YVhqK2RtWmIrTHNiYVJhd3MwcTlOMldNdk9sMjdOZzg2cklLc0Yrc3dBUjJhL2ZwbkFiN1JQUVlxWElmYzh6WGJPYm5vSHFSM2dBditxSkw4bzZMQUtLMkFubVJ2VURaMmZOVUE4QTlqTlZDcFl6VFlkK3J0OE1BSG9xd1NJZVpFQzI4TXQyRlpzMnJlQzc2VUtLRkdpM09sMk1wazR2dXoyU0RzSHFmMzJpcmNGVVc4cTZlRjMrZHRRVGhwM3ZUUjgvS1RBdHpUSHR4RW1NcVpXQ2RUQ1VmMXJ5UFpHL0VXYUV6aVAwMW0rZFpENk1VQi81bmI1NkVlWmJsY1g0MWkyamFGa2NJY1VMNGVDRk1US1RsZi8wZWFKL1VJUGlBRjZ1N1dZczlUSjFadVJMQXNUZ0RkOHFSZXliY283UGhtMUY3cElOOXJSOWNwRWlna0tzSGdvQXVBQmY1STFvSGV0Y2VSUE1VenpxRUZ4a2Jtakg3WjljakJ4dmZhckc1OXhHclNmZU92S09QbDBMNFVlRFB0aVhtZWwwcDdiUFA2ME5KK1V6Y3AwMnk3MXZpaEhSeWVacnUzY1ltakh3WkRWTnM0ZnpaWlNtRDk1eldxdXlvaTZWUDlTaW9SeGhaQUhPTkJPMFh6UHlCVzNXOUlvRVRwOWw3UHg2bFhZWGZhY1BoMmg2YkxKQ3hRVTNqcEFpdzVCMjRocndNQnlIZ2VHVGdTck5nd2ppTzZZQ3Z5N2Zsd1JHSmsrT1c3Tm9pTG4zVUFoMEdObEJ1dWhwbHJGd0RRczF4dmNXYVBEakdJelBvZ3FDUHpzaEQ4SHgvTUZBdzJUSS9FTUh5aHlrTzk0cE03cWwxYnZ5cU5JUnF2d2lsenEzVEpMbDNkdU4zcG5zYWhHVFM0NytjL0RZU2pKd2RwdGlqZ0tVVGtKZ2ZIRnhlNThCNnJqL2JOSTQ1ZzdPSDBBbE1oOXNuVUdrYmdUWEM3SkN3UG02dzVsaEtLTlhvUUE1bXJTdnF4dU1LZVNzT2FDQmI0YUl5Ni9ia0F2OWJiZDZXR2VyZGtoUGlWaEg1S2d1QVMzL1dVaHpsYlh0T3FBTEI3RUplY0t5RVordWVOL0lQN0xqQXVaVmF2cFNVRDRNU2RXb21HNnBuTUpYMHpMeHZ4ZXFFV1VtRG5aeitFbWtha21PV2ZPcXR3STNGanZ4VDYwWkp4emxjMWdPM0g1dWk0WHVRSWVSRzd6NERBZzVuT3pBQytZb3hXS0lhMjlmRUhTbTkranF3RkVhc0VlUWllMVV0NXhPelJtcmlsK0pwNGxOMHlzOGJGVjBKa0VNbTgwMjVCMmlMclBzZnB5MHRZZGV0WVN2MFBJZFFUNTJPb05QcWF3WEcwdThNMlcyUTlpeml4SjdiRGJBUmRSZlFSRmMya0NqYUpsRXgxeWI1Mk5NcVRnbmtBSnVpSFlqdkJ6eTdmZUsvMStuUklFbzEvR1paOC92cGRIc2JBSi9nWlduR2E4ZkpXWTZEYlMxWXlSWklWaWpzQ0tNMVRXdEdUZEpVNUJhVkxERHpTWVU4STg3TEZYM2x1dWpyVGdvUG9uL3pXVWRWZWtqd3YxOENnR3Q1YVR4bGJSZnBmampyWmRjbVFaekZVajBiOFlPNktVVHVSRDloK3lhbEtvT3lHeGFzQ2pIaGh5cGU1Q1IzZktMTXQ5MTE1WitvSnZzTVVJb1p5S1dDOE9iVjZjeXhRQ2x4OFQzem5ocFlabmRGZGpKb25SQTBnWkMrbDhhQVBpUktjMWMxYStMbUx3VFNNdnIxbkVybk5Cb00vVmJWenVPdEJmTEhUamhYd0JNaEZLT3QxM0JhMUlpdTJQblc3WGV4d3VxSTBKZ2crTUttZ2J1TXUzdTdDUFZ3NUFsY3pTYndQa1NTVmVoSk9ra0R3SHNJVlA5NW9XeDAzNkRKbGJDOEFid3Q4Q2NsVXhxejNyTjRiT2F4ZHYwYy9rdGxCZzdhTTNqRlJNbUUwam9mMVM3WWNZUUxQV2orbDQ2M1BEUWFLOExvSEFROTJLT1VBdU9RdzlyS1p2V3NMNituajMrRzZvYTJ1RVU2STA4RW5vS2R6VUlnTzdiWmxEUFRXS2VVYjBVQUppWDVudnFNMnM3VHlUOUt3M3NYamt1UlpSQ0xtbFd0c0tWcnpuMTMvcmZhbXFnRFNjVWNORU81RXFCUnVIT01MOG1haEkvZG5EYmQ5dzZXSUhvc2xqQT09OjpiOTQzZDMwNTEwNmFhNDk5");
		System.out.println("Dec Data : " + decData);
		

	}

}

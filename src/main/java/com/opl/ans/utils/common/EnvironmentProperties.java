package com.opl.ans.utils.common;

import java.util.Base64;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public interface EnvironmentProperties {

	Logger logger = LoggerFactory.getLogger(EnvironmentProperties.class);
	String DATABASE_ENCRYPTION_KEY = "EU_KEY"; // THIS KEY IS USE FOR COMMON NOTIFICATION CODE. DO NOT CHANGE.
	String DATABASE_ENCRYPTION_KEY_ORACLE = "EU_KEY_ORACLE"; // THIS KEY IS USE FOR COMMON NOTIFICATION CODE. DO NOT CHANGE.
	String SERVER_IPS_FOR_AUTHENTICATION = "SERVER_IPS_FOR_AUTHENTICATION";
	String NIC_API_ENCRYPTION_KEY = "NIC_API_ENCRYPTION_KEY";
	String ENCRYPTION_AES_CBC_PKC5 = "ENCRYPTION_AES_CBC_PKC5";
	String DMS_SECRET_KEY = "DMS_SECRET_KEY";
	String ITR_MSME_KEY = "ITR_MSME_KEY";
	String IS_DB_PASSWORD_ENCRYPTED = "IS_DB_PASSWORD_ENCRYPTED";

	static String getValue(String key) {
		return getValue(key, false);
	}

	static String getValue(String key, boolean isGetDecodedValue) {
		try {

			if (OPLUtils.isObjectNullOrEmpty(key))
				return null;
			String value = System.getenv(key);
			if (!isGetDecodedValue)
				return value;
			if(OPLUtils.isObjectNullOrEmpty(value))
				return null;
			return new String(Base64.getDecoder().decode(value));
		} catch (Exception e) {
			logger.error("Exception while call getValue :::",e);
			return null;
		}
	}
}

package com.opl.ans.utils.common;

import org.springframework.stereotype.Component;

import java.util.Base64;

@Component
public interface EnvironmentProperties {

    String DB_EU_KEY = "DB_EU_KEY";

    static String getValue(String key) {
        return getValue(key, false);
    }

    static String getValue(String key, boolean isGetDecodedValue) {
        if (OPLUtils.isObjectNullOrEmpty(key))
            return null;
        String value = System.getenv(key);
        if (!isGetDecodedValue)
            return value;
        return new String(Base64.getDecoder().decode(value));
    }
}

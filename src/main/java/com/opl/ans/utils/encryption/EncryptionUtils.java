package com.opl.ans.utils.encryption;

import com.opl.ans.utils.common.OPLUtils;
import com.opl.ans.utils.enums.DataBaseType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Convert;
import lombok.extern.slf4j.Slf4j;

import static com.opl.ans.utils.common.DatabaseTypeChecker.getDatabaseType;


@Convert
@Slf4j
public class EncryptionUtils implements AttributeConverter<String, String> {


    public String convertToDatabaseColumn(String plainText) {
        try {
            if (!OPLUtils.isObjectNullOrEmpty(plainText)) {
                if (DataBaseType.MY_SQL.equals(getDatabaseType())) {
                    return MYSQLEncryption.encrypt(plainText);
                } else if (DataBaseType.ORACLE.equals(getDatabaseType())) {
                    return ORACLEEncryption.encrypt(plainText);
                }
            }
        } catch (Exception e) {
            log.error("error while encrypting data : {}", plainText, e);
        }
        return null;
    }

    public String convertToEntityAttribute(String encryptedText) {
        try {
            if (!OPLUtils.isObjectNullOrEmpty(encryptedText)) {
                if (DataBaseType.MY_SQL.equals(getDatabaseType())) {
                    return MYSQLEncryption.decrypt(encryptedText);
                } else if (DataBaseType.ORACLE.equals(getDatabaseType())) {
                    return ORACLEEncryption.decrypt(encryptedText);
                }
            }
        } catch (Exception e) {
            log.error("error while decrypting data : {}", encryptedText, e);
        }
        return null;
    }
}

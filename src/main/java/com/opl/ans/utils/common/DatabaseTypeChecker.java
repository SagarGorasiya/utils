package com.opl.ans.utils.common;

import com.opl.ans.utils.config.DataSourceProvider;
import com.opl.ans.utils.enums.DataBaseType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DatabaseTypeChecker {

    /**
     * If you are using ORACLE db then make this flag true
     * If you are using MYSQL db then make this flag false
     */
    public static final boolean IS_COMPRESSION_DISABLED = true;

    /**
     * If you are using ORACLE db then set value = 'com.opl.ans.config.utils.CustomIdGenerator'
     * If you are using MYSQL db then set value = 'native'
     */
    public static final String ID_GENERATOR_STRATEGY = "com.opl.ans.config.utils.CustomIdGenerator";

    /**
     * If you are using ORACLE db then set value = 'com.opl.ans.common.service.auth.utils.CustomIdGenerator'
     * If you are using MYSQL db then set value = 'native'
     */
    public static final String ID_GENERATOR_STRATEGY_AUTH = "com.opl.ans.common.service.auth.utils.CustomIdGenerator";
        
    /**
     * If you are using ORACLE db then set value = 'com.opl.ans.common.logs.service.utils.CustomIdGenerator'
     * If you are using MYSQL db then set value = 'native'
     */
    public static final String ID_GENERATOR_STRATEGY_LOGS = "com.opl.ans.common.logs.service.utils.CustomIdGenerator";
    
    

    @SuppressWarnings("unused")
    public static DataBaseType getDatabaseType() {
        String databaseUrl = DataSourceProvider.getDatabaseName();
        if (databaseUrl.contains("mysql")) {
            return DataBaseType.MY_SQL;
        } else if (databaseUrl.contains("oracle")) {
            return DataBaseType.ORACLE;
        }
        return null;
    }
}

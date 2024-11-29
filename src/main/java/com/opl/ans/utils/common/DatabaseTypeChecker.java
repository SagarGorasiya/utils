package com.opl.ans.utils.common;

import com.opl.ans.utils.config.DataSourceProvider;
import com.opl.ans.utils.enums.DataBaseType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DatabaseTypeChecker {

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

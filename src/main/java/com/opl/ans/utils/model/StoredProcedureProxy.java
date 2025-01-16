package com.opl.ans.utils.model;

import jakarta.persistence.ParameterMode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StoredProcedureProxy {
    private String parameterName;
    private Class<?> type;
    private ParameterMode mode;
    private Object value;
}

package com.opl.ans.utils.enums;

import lombok.Getter;

@Getter
public enum ConfigurationType {
    Journey(1,"Journey"),
    Web(2,"Web");


    private final Integer id;
    private final String name;

    private ConfigurationType(Integer id, String name) {
        this.id = id;
        this.name = name;
    }
}

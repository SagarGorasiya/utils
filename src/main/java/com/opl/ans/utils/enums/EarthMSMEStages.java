package com.opl.ans.utils.enums;

import lombok.Getter;

@Getter
public enum EarthMSMEStages {
    PAN(1, "Pan"),
    UDYAM(2, "Udyam"),
    GST(3, "GST"),
    BANK_STATEMENT(4, "BS"),
    ITR(5, "ITR"),

    BUREAU(6, "Bureau");

    private final Integer id;
    private final String name;

    private EarthMSMEStages(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

}

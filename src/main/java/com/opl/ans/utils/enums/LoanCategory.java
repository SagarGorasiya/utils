package com.opl.ans.utils.enums;

public enum LoanCategory {

    BUSINESS(1l, "Bsiness Loan"), RETAIL(2l, "Retail Loan"), AGRI(3l, "Agri Loan");

    private Long id;
    private String name;

    private LoanCategory(Long id, String name){
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public static LoanCategory fromId(Long v) {
        for (LoanCategory c : LoanCategory.values()) {
            if (c.id.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v != null ? v.toString() : null);
    }

}


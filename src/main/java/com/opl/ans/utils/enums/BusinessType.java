package com.opl.ans.utils.enums;

public enum BusinessType {

	EXISTING_BUSINESS(1l, "Existing Business", "eb"), 
	PERSONAL_LOAN(3l, "Personal Loan", "pl"),
	HOME_LOAN(5l, "Home Loan", "hl"), 
	EDUCATION_LOAN(9l, "Education Loan", "el"), 
	MUDRA_LOAN(10l, "Mudra Loan", "ml"),
	AGRI_LOAN(11l, "Agri Loan", "al"),
	LIVELIHOOD_LOAN(12l, "Livelihood Loan", "ll");

	private Long id;
	private String value;
	private String code;

	private BusinessType(Long id, String value, String code) {
		this.id = id;
		this.value = value;
		this.code = code;
	}

	public Long getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public String getCode() {
		return code;
	}

	public static BusinessType fromId(Long v) {
		for (BusinessType c : BusinessType.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static BusinessType[] getAll() {
		return BusinessType.values();
	}

}

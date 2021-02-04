package com.opl.ans.utils.enums;

public enum BusinessType {

	EXISTING_BUSINESS(1l, "Existing Business"), PERSONAL_LOAN(3l, "Personal Loan"), HOME_LOAN(5l, "Home Loan"),
	EDUCATION_LOAN(9l, "Education Loan"), MUDRA_LOAN(10l, "Mudra Loan");

	private Long id;
	private String value;

	private BusinessType(Long id, String value) {
		this.id = id;
		this.value = value;
	}

	public Long getId() {
		return id;
	}

	public String getValue() {
		return value;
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

package com.opl.ans.utils.enums;

public enum LoanType {

	HOME_LOAN(3, "Home Loan", "Home Loan"),
    EDUCATION_LOAN(8, "Education Loan", "Education Loan"),
    WORKING_CAPITAL(1, "Working Capital", "Working Capital"),
    TERM_LOAN(2, "Term Loan", "Term Loan"),
    BUSINESS_ACTIVITY(4, "Business Activity", "Business Activity"),
    AGRICULTURE_INFRASTRUCTURE(6, "Agriculture Infrastructure", "Agriculture Infrastructure"),
	LIVELIHOODS_LOAN(5, "Livelihoods Loans", "Livelihoods Loans");

	private final Integer id;
	private final String value;
	private final String description;

	LoanType(Integer id, String value, String description) {
		this.id = id;
		this.value = value;
		this.description = description;
	}

	public Integer getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public String getDescription() {
		return description;
	}
	
	public static LoanType getById(Integer v) {
		for (LoanType c : LoanType.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static LoanType[] getAll() {
		return LoanType.values();

	}

}

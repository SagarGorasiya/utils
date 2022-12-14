package com.opl.ans.utils.enums;

public enum STPStages {

	NOT_INITIATED(1, "Not Initiated"), 
	PRE_DIGITAL_SANCTION(2, "Pre-Digital Sanction"), 
	OFFERS(3, "Offers"),
	SELECTION_LOAN_DEPOSIT_ACNT(4, "Selection Loan Deposit A/c"), 
	LOAN_AGREEMENT(5, "Loan Agreement"), 
	E_MANDATE(6, "E-mandate"),
	PRE_DISBURSMENT(7, "Pre-Disbursment"),
	COMPLETED(8, "Completed"); 

	private Integer id;
	private String value;

	private STPStages(Integer id, String value) {
		this.id = id;
		this.value = value;
	}

	public Integer getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public static STPStages fromId(Integer v) {
		for (STPStages c : STPStages.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}
	
	public static STPStages fromName(String name) {
		for (STPStages stage : STPStages.values()) {
			if (stage.name().equalsIgnoreCase(name)) {
				return stage;
			}
		}
		return null;
	}

	public static STPStages[] getAll() {
		return STPStages.values();
	}
}

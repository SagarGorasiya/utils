package com.opl.ans.utils.enums;

public enum CbsLoginTypeMaster {

	MOBILE(1l, "Mobile"),
	PAN(2l, "Pan"),
	CIF_NUMBER(3l, "CifNumber"),
	LOAN_ACCOUNT_NUMBER(4l, "LoanAccountNumber"),
	SAVING_ACCOUNT_NUMBER(5l, "SavingAccountNumber");
	

	private Long id;
	private String value;
	
	private CbsLoginTypeMaster(Long id, String value) {
		this.id = id;
		this.value = value;
	}

	public Long getId() {
		return id;
	}

	public String getValue() {
		return value;
	}
	
	public static CbsLoginTypeMaster getById(Long id) {
		for(CbsLoginTypeMaster c : CbsLoginTypeMaster.values()) {
			if(c.id.equals(id)) {
				return c;
			}
		}
		throw new IllegalArgumentException(id != null ? id.toString() : null);
	}
	
	
}

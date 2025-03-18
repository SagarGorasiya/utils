package com.opl.ans.utils.enums;

public enum CBSAPIType {

	PAN_VERIFICATION(1, "PAN_VERIFICATION"), 
	UDYAM_SEND_OTP(2, "UDYAM_SEND_OTP"), 
	UDYAM_VALIDATE_OTP(3, "UDYAM_VALIDATE_OTP"),
	GET_CIF_BY_PAN(4, "GET_CIF_BY_PAN"),
	EXISTING_LOAN_DETAILS(5, "EXISTING_LOAN_DETAILS"),
	CUSTOMER_DETAILS(5, "CUSTOMER_DETAILS"),
	CGTMSE(6, "CGTMSE"),
	SMS(7, "SMS"),
	DEDUPE(8, "DEDUPE"),
	LIABILITY(9, "LIABILITY");

	private Integer id;
	private String value;

	private CBSAPIType(Integer id, String value) {
		this.id = id;
		this.value = value;
	}

	public Integer getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public static CBSAPIType fromId(Integer v) {
		for (CBSAPIType c : CBSAPIType.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}
}

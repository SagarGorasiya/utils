package com.opl.ans.utils.enums;

public enum CoApplicantStage {

	IDENTITY_VERIFICATION(1, "Identity Verification"), 
	PERSONAL_DETAILS(2, "Personal Details"),
	CONSENT(3, "Consent"), 
	BUREAU_DETAILS(4, "Bureau Details"), 
	ITR(5, "ITR"), 
	BANK_STATEMENT(6, "Bank Statement"), 
	CREDIT_DETAILS(7, "Credit Details"), 
	UPLOAD_DOCUMENTS(8, "Upload Documents"),
	COMPLETED(9, "Completed"),
	CANCELLED(49, "Cancelled"),
	APPLICATION_EXPIRE(50, "Application Expire"),

	PL_BRANCH_SELECTION(101, "Branch Selection"),
	PL_REQUIRED_DOCUMENTS(102, "Required Documents"),
	PL_IDENTITY_VERIFICATION(103, "Identity Verification"),
	PL_INCOME_TAX_RETURN(113, "ITR"),
	PL_BANK_STATEMENT(104, "Bank Statement"),
	PL_PERSONAL_DETAILS(105, "Personal Details"),
	PL_LOAN_DETAILS(106, "Loan Details"),
	PL_CREDIT_DETAILS(107, "Credit Details"),
	PL_APPLICANT_DETAILS(108, "Applicant Details"),
	PL_MATCHES(109, "Matches"),
	PL_GET_DIGITAL_APPROVAL(110, "Get Digital Approval"),
	PL_PROVISIONAL_KFS(111, "Provisional KFS"),
	PL_DIGITAL_APPROVAL(112, "Digital Approval");

	private Integer id;
	private String value;

	private CoApplicantStage(Integer id, String value) {
		this.id = id;
		this.value = value;
	}

	public Integer getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public static CoApplicantStage fromId(Integer v) {
		for (CoApplicantStage c : CoApplicantStage.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static CoApplicantStage[] getAll() {
		return CoApplicantStage.values();
	}

}

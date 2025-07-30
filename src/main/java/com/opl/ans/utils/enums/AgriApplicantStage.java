package com.opl.ans.utils.enums;

import lombok.Getter;

@Getter
public enum AgriApplicantStage {

	MCQ(1, "Required Basic Document"), 
	IDENTITY_VERIFICATION(2, "Identity Verification"), 
	PERSONAL_DETAILS(3, "Personal Details"),
	ITR(4, "ITR"), 
	BANK_STATEMENT(5, "Bank Statement"),
	LOAN_DETAILS(6, "Loan Details"),
	BUREAU_DETAILS(7, "Bureau Details"),
	CREDIT_DETAILS(8, "Credit Details"), 
	UPLOAD_DOCUMENTS(9, "Upload Documents"),
	APPLICANT_DETAILS(10, "Applicant Details"), 
	MATCHES(11, "Matches"),
	BRANCH_SELECTION(12, "Branch Selection"), 
	COMPLETED(13, "Completed"),
	FINANCIAL_DETAILS(14, "Financial Details"),
	FISHERY_DETAILS(15, "Fishery Details"),
	GUARANTOR_DETAILS(16, "Guarantor Details"),
	CANCELLED(49, "Cancelled"),
	APPLICATION_EXPIRE(50, "Application Expire"),
	
	DEPOSITOR_DETAILS(17, "Depositor Details"),
	REGISTRED_ACCOUNT(18, "Registred Account Details"),
	NWR_SELECTION(19, "NWR Selection"),
	COMMODITY_DETAILS(20, "Commodity Details"),
	ACTIVE_NWR_DETAILS(21, "Active NWR Details"),
	FARMER_CONSENT(22, "Farmer Consent"),
	// ADDED FOR EKUN NEW CHANGES --WDRA-133
	MUDRA_GSTIN_LIST_DETAILS(23, "Mudra GSTIN List Details"),
	MUDRA_GST_DETAILS(24, "Mudra GST Details"),

	GET_DIGITAL_APPROVAL(25, "Get Digital Approval"),
	PROVISIONAL_KFS(26, "Provisional KFS"),
	DIGITAL_APPROVAL(27, "Digital Approval");


	private final Integer id;
	private final String value;

	AgriApplicantStage(Integer id, String value) {
		this.id = id;
		this.value = value;
	}

    public static AgriApplicantStage fromId(Integer v) {
		for (AgriApplicantStage c : AgriApplicantStage.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static AgriApplicantStage[] getAll() {
		return AgriApplicantStage.values();
	}

}

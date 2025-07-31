package com.opl.ans.utils.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MsmeApplicantStage {

	MCQ(1, "Required Basic Document", 2),
	IDENTITY_VERIFICATION(2, "Identity Verification", 3),
	PERSONAL_DETAILS(3, "Personal Details", 8),
	ITR(4, "ITR", 6),
	BANK_STATEMENT(5, "Bank Statement", 7),
	LOAN_DETAILS(6, "Loan Details", 10),
	BUREAU_DETAILS(7, "Bureau Details", 22),
	CREDIT_DETAILS(8, "Credit Details", 12),
	UPLOAD_DOCUMENTS(9, "Upload Documents", 13),
	MUDRA_GSTIN_LIST_DETAILS(14, "Mudra GSTIN List Details", 4),
	MUDRA_GST_DETAILS(15, "Mudra GST Details", 5),
	MUDRA_BUSINESS_DETAILS(16, "Business Details", 9),
	MUDRA_ASSOCIATE_CONCERN(17, "Associate Concerns", 11),
	MUDRA_BUSINESS_LOAN_DETAILS(18, "Business Loan Details", 10),
	APPLICANT_DETAILS(10, "Applicant Details", 14),
	MATCHES(11, "Matches", 15),
	BRANCH_SELECTION(12, "Branch Selection", 18),

	PREVIEW_OFFER(19,"Preview Offer", 16),
	KEY_FACT_STATEMENT(20, "Key Fact Statement", 17),

	COMPLETED(13, "Completed", 19),
	CANCELLED(49, "Cancelled", 20),
	APPLICATION_EXPIRE(50, "Application Expire", 21),
	GET_DIGITAL_APPROVAL(25, "Get Digital Approval",22),
	PROVISIONAL_KFS(26, "Provisional KFS",23),
	DIGITAL_APPROVAL(27, "Digital Approval",24);

	private final Integer id;
	private final String value;
	private final Integer componentId;

	public static MsmeApplicantStage fromId(Integer v) {
		for (MsmeApplicantStage c : MsmeApplicantStage.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static MsmeApplicantStage fromComponentId(Integer v) {
		for (MsmeApplicantStage c : MsmeApplicantStage.values()) {
			if (c.componentId.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static MsmeApplicantStage[] getAll() {
		return MsmeApplicantStage.values();
	}

}

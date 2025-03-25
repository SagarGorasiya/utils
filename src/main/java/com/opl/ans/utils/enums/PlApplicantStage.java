package com.opl.ans.utils.enums;

public enum PlApplicantStage {

	MCQ(1, "Required Basic Document"), 
	PROFILE_DETAILS(2, "Profile Details"), 
	ITR(3, "ITR"),
	OFFER_SELECTION(4, "Offer Selection"), 
	KFS(5, "KFS"), 
	DOCUMENT_SIGNING(6, "Document Signing"), 
	EMANDATE(7, "E Mandate"),
	COMPLETED(8, "Completed"),
	CANCELLED(49, "Cancelled"),
	APPLICATION_EXPIRED(50, "Application Expired"),
	IN_ELIGIBLE(9 , "In-Eligible")
	;

	private Integer id;
	private String value;

	private PlApplicantStage(Integer id, String value) {
		this.id = id;
		this.value = value;
	}

	public Integer getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public static PlApplicantStage fromId(Integer v) {
		for (PlApplicantStage c : PlApplicantStage.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static PlApplicantStage[] getAll() {
		return PlApplicantStage.values();
	}

}

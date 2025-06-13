package com.opl.ans.utils.enums;

public enum PlusPersonalApplicantStage {

    REQUIRED_DOCUMENT(1, "Required Basic Document"),
    PROFILE_DETAILS(2, "Profile Details"),
    ITR(3, "ITR"),
    OFFER_SELECTION(4, "Offer Selection"),
    KFS(5, "Key Fact Statement"),
    DOCUMENT_SIGNING(6, "Document Signing"),
    E_MANDATE(7, "E-Mandate"),
//    DISBURSEMENT(8, "Disbursement"),
    COMPLETED(8, "Completed"),
    CANCELLED(49, "Cancelled"),
    APPLICATION_EXPIRE(50, "Application Expire"),

    BRANCH_SELECTION(12, "Branch Selection"),
    NABARD_REQUIRED_DOCUMENT(1, "Required Documents"),
    IDENTITY_VERIFICATION(2, "Identity Verification"),
    BANK_STATEMENT(5, "Bank Statement"),
    MUDRA_BUSINESS_DETAILS(16, "Business Details"),
    MUDRA_BUSINESS_LOAN_DETAILS(18, "Business Loan Details"),
    CREDIT_DETAILS(8, "Credit Details"),
    APPLICANT_DETAILS(10, "Applicant Details"),
    MATCHES(11, "Matches"),
    GET_DIGITAL_APPROVAL(25, "Get Digital Approval"),
    PROVISIONAL_KFS(26, "Provisional KFS"),
    DIGITAL_APPROVAL(27, "Digital Approval");

    private Integer id;
    private String value;

    PlusPersonalApplicantStage(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    public Integer getId() {
        return id;
    }

    public String getValue() {
        return value;
    }

    public static PlusPersonalApplicantStage fromId(Integer v) {
        for (PlusPersonalApplicantStage c : PlusPersonalApplicantStage.values()) {
            if (c.id.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v != null ? v.toString() : null);
    }

    public static PlusPersonalApplicantStage[] getAll() {
        return PlusPersonalApplicantStage.values();
    }

}

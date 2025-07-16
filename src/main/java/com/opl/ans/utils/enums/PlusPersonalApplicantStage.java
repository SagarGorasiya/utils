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

    BRANCH_SELECTION(101, "Branch Selection"),
    MCQ(102, "Required Documents"),
    IDENTITY_VERIFICATION(103, "Identity Verification"),
    INCOME_TAX_RETURN(113, "ITR"),
    BANK_STATEMENT(104, "Bank Statement"),
    PERSONAL_DETAILS(105, "Personal Details"),
    LOAN_DETAILS(106, "Loan Details"),
    CREDIT_DETAILS(107, "Credit Details"),
    APPLICANT_DETAILS(108, "Applicant Details"),
    MATCHES(109, "Matches"),
    GET_DIGITAL_APPROVAL(110, "Get Digital Approval"),
    PROVISIONAL_KFS(111, "Provisional KFS"),
    DIGITAL_APPROVAL(112, "Digital Approval");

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

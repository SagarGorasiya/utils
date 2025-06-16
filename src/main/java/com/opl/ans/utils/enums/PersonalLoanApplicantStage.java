package com.opl.ans.utils.enums;

public enum PersonalLoanApplicantStage {
    BRANCH_SELECTION(12, "Branch Selection"),
    REQUIRED_DOCUMENT(1, "Required Documents"),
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

    PersonalLoanApplicantStage(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    public Integer getId() {
        return id;
    }

    public String getValue() {
        return value;
    }

    public static PersonalLoanApplicantStage fromId(Integer v) {
        for (PersonalLoanApplicantStage c : PersonalLoanApplicantStage.values()) {
            if (c.id.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v != null ? v.toString() : null);
    }

    public static PersonalLoanApplicantStage[] getAll() {
        return PersonalLoanApplicantStage.values();
    }

}

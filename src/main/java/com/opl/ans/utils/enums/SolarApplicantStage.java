package com.opl.ans.utils.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SolarApplicantStage {
    MCQ(1, "Required Basic Document"),
    BASIC_DETAILS(2, "Basic Details"),
    IDENTITY_VERIFICATION(3, "Identity Verification"),
    SOLAR_INSTALLATION_DETAILS(4, "Solar Installation Details"),
    CREDIT_DETAILS(5, "Credit Details"),
    UPLOAD_DOCUMENTS(6, "Credit Details"),
    APPLICANT_DETAILS(12, "Applicant Details"),
    MATCHES(7, "Matches"),
    BRANCH_SELECTION(8, "Branch Selection"),
    COMPLETED(9, "Completed"),
    ITR(10,"ITR"),
    BANK_STATEMENT(11,"Bank Statement"),
    CANCELLED(49, "Cancelled"),
    APPLICATION_EXPIRE(50, "Application Expire"),
    UPLOAD_DOCUMENTS(6, "Credit Details");

    private Integer id;
    private String value;

    public static SolarApplicantStage fromId(Integer v) {
        for (SolarApplicantStage c : SolarApplicantStage.values()) {
            if (c.id.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v != null ? v.toString() : null);
    }

    public static SolarApplicantStage[] getAll() {
        return SolarApplicantStage.values();
    }
}

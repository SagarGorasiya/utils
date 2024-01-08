package com.opl.ans.utils.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SolarApplicantStage {
    MCQ(1, "Required Basic Document"),
    IDENTITY_VERIFICATION(2, "Identity Verification"),
    PERSONAL_DETAILS(3, "Personal Details"),
    CREDIT_DETAILS(4, "Credit Details"),
    APPLICANT_DETAILS(5, "Applicant Details"),
    MATCHES(6, "Matches"),
    BRANCH_SELECTION(7, "Branch Selection"),
    COMPLETED(8, "Completed"),
    CANCELLED(49, "Cancelled"),
    APPLICATION_EXPIRE(50, "Application Expire");

    private final Integer id;
    private final String value;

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

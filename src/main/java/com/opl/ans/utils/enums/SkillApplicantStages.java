package com.opl.ans.utils.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ParimalPambhar
 * @version 1.0
 * @since 17-07-2025 11:38
 */

@Getter
@AllArgsConstructor
public enum SkillApplicantStages {

    MCQ(1, "Required Basic Document"),
    IDENTITY_VERIFICATION(2, "Identity Verification"),
    PERSONAL_DETAILS(3, "Personal Details"),
    ITR(4, "ITR"),
    BANK_STATEMENT(5, "Bank Statement"),
    COURSE_LOAN_DETAILS(6, "Course & Loan Details"),
    CREDIT_DETAILS(7, "Credit Details"),
    UPLOAD_DOCUMENTS(8, "Upload Documents"),
    APPLICANT_DETAILS(9, "Applicant Details"),
    MATCHES(10, "Matches"),
    BRANCH_SELECTION(11, "Branch Selection"),
    COMPLETED(12, "Completed"),
    CANCELLED(49, "Cancelled"),
    APPLICATION_EXPIRE(50, "Application Expire");

    private final Integer id;
    private final String value;

    public static SkillApplicantStages fromId(Integer v) {
        for (SkillApplicantStages c : SkillApplicantStages.values()) {
            if (c.id.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v != null ? v.toString() : null);
    }

    public static SkillApplicantStages[] getAll() {
        return SkillApplicantStages.values();
    }
}

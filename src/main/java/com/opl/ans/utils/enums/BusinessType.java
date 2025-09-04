package com.opl.ans.utils.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BusinessType {

	EXISTING_BUSINESS(1L, "Business Loan", "eb", 1, 1L),
	PERSONAL_LOAN(3L, "Personal Loan", "pl", 2, 2L),
	HOME_LOAN(5L, "Home Loan", "hl", 2, 2L),
	EDUCATION_LOAN(9L, "Education Loan", "el", 2,2L),
	MUDRA_LOAN(10L, "Mudra Loan", "ml", 1, 1L),
	AGRI_LOAN(11L, "Agri Loan", "al", 11, 3L),
	LIVELIHOOD_LOAN(12L, "Livelihood Loan", "ll", 12, 2L),
	AGRI_LOAN_KISAN_CREDIT_CARD(14L,"Agri Loan- Kisan Credit Card","al",14,3L),
	RENEWABLE_ENERGY(15L,"Renewable Energy","sl",15, 2L),
	SKILL_LOAN(18L,"Skill Loan","CGFSSD",18, 18L),
    EXPORTER_CREDIT_LOAN(20L,"Exporter Credit Loan","ECG",20, 20L);


	private final Long id;
	private final String value;
	private final String code;
	private final Integer profileBusinessType;
	private final Long loanCategoryId;

    public static BusinessType fromId(Long v) {
		for (BusinessType c : BusinessType.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static BusinessType[] getAll() {
		return BusinessType.values();
	}

}

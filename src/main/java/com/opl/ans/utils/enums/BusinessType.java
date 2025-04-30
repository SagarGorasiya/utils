package com.opl.ans.utils.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BusinessType {

	EXISTING_BUSINESS(1L, "Business Loan", "eb", 1),
	PERSONAL_LOAN(3L, "Personal Loan", "pl", 2),
	HOME_LOAN(5L, "Home Loan", "hl", 2),
	EDUCATION_LOAN(9L, "Education Loan", "el", 2),
	MUDRA_LOAN(10L, "Mudra Loan", "ml", 1),
	AGRI_LOAN(11L, "Agri Loan", "al", 11),
	LIVELIHOOD_LOAN(12L, "NRLM SHG Loan", "ll", 12),
	AGRI_LOAN_KISAN_CREDIT_CARD(14L,"Agri Loan- Kisan Credit Card","al",14),
	RENEWABLE_ENERGY(15L,"Renewable Energy","sl",15);
	

	private final Long id;
	private final String value;
	private final String code;
	private final Integer profileBusinessType;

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

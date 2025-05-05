package com.opl.ans.utils.enums;

public enum BusinessType {

	EXISTING_BUSINESS(1L, "Business Loan", "eb", 1, 1L),
	PERSONAL_LOAN(3L, "Personal Loan", "pl", 2, 2L),
	HOME_LOAN(5L, "Home Loan", "hl", 2, 2L),
	EDUCATION_LOAN(9L, "Education Loan", "el", 2,2L),
	MUDRA_LOAN(10L, "Mudra Loan", "ml", 1, 1L),
	AGRI_LOAN(11L, "Agri Loan", "al", 11, 3L),
	LIVELIHOOD_LOAN(12L, "Livelihood Loan", "ll", 12, 2L),
	AGRI_LOAN_KISAN_CREDIT_CARD(14L,"Agri Loan- Kisan Credit Card","al",14,3L),
	RENEWABLE_ENERGY(15L,"Renewable Energy","sl",15, 2L);
	

	private Long id;
	private String value;
	private String code;
	private Integer profileBusinessType;
	private Long loanCategoryId;

	private BusinessType(Long id, String value, String code, Integer profileBusinessType, Long loanCategoryId) {
		this.id = id;
		this.value = value;
		this.code = code;
		this.profileBusinessType = profileBusinessType;
		this.loanCategoryId = loanCategoryId;

	}

	public Long getLoanCategoryId() {
		return loanCategoryId;
	}

	public Long getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public String getCode() {
		return code;
	}
	public Integer getProfileBusinessType() {
		return profileBusinessType;
	}
	public void setProfileBusinessType(Integer profileBusinessType) {
		this.profileBusinessType = profileBusinessType;
	}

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

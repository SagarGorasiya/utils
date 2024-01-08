package com.opl.ans.utils.enums;

public enum BusinessType {

	EXISTING_BUSINESS(1L, "Business Loan", "eb", 1),
	PERSONAL_LOAN(3L, "Personal Loan", "pl", 2),
	HOME_LOAN(5L, "Home Loan", "hl", 2),
	EDUCATION_LOAN(9L, "Education Loan", "el", 2),
	MUDRA_LOAN(10L, "Mudra Loan", "ml", 1),
	AGRI_LOAN(11L, "Agri Loan", "al", 11),
	LIVELIHOOD_LOAN(12L, "Livelihood Loan", "ll", 12),
	AGRI_LOAN_KISAN_CREDIT_CARD(14L,"Agri Loan- Kisan Credit Card","al",14),
	SOLAR_ROOF_TOP(15L,"Solar Roof Top Loan","sl",15);
	

	private Long id;
	private String value;
	private String code;
	private Integer profileBusinessType;

	private BusinessType(Long id, String value, String code, Integer profileBusinessType) {
		this.id = id;
		this.value = value;
		this.code = code;
		this.profileBusinessType = profileBusinessType;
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

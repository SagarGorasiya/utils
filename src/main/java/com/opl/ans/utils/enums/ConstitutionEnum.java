package com.opl.ans.utils.enums;

public enum ConstitutionEnum {
	
	ASSOCIATION_OF_PERSONS(1, "Association of Persons (AOP)"), 
	BODY_OF_INDIVIDUALS(2, "Body of Individuals (BOI) "), 
	PRIVATE_LIMITED(3, "Private Limited"),
	PUBLIC_LTD_UNLISTED(4, "Public Ltd - Unlisted"), 
	ONE_PERSON_COMPANY(5, "One Person Company"),
	LIMITED_LIABILITY_PARTNERSHIP(6, "Limited Liability Partnership"), 
	PARTNERSHIP(7, "Partnership"), 
	LIMITED_LIABILITY_PARTNERSHIP_LLP(8, "Limited Liability Partnership (LLP)"),
	GOVERNMENT_ENTITY(9, "Government Entity"),
	OTHERS(10, "Others"),
	HUF(11, "HUF"),
	SOLE_PROPRIETORSHIP(12, "Sole-Proprietorship"),
	TRUST(13, "Trust");

	private Integer id;
	private String value;

	private ConstitutionEnum(Integer id, String value) {
		this.id = id;
		this.value = value;
	}

	public Integer getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public static ConstitutionEnum fromId(Integer v) {
		for (ConstitutionEnum c : ConstitutionEnum.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static ConstitutionEnum[] getAll() {
		return ConstitutionEnum.values();
	}

}

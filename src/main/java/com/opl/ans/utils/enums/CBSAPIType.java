package com.opl.ans.utils.enums;

public enum CBSAPIType {

	PAN_VERIFICATION(1, "PAN_VERIFICATION"), 
	BODY_OF_INDIVIDUALS(2, "");

	private Integer id;
	private String value;

	private CBSAPIType(Integer id, String value) {
		this.id = id;
		this.value = value;
	}

	public Integer getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public static CBSAPIType fromId(Integer v) {
		for (CBSAPIType c : CBSAPIType.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}
}

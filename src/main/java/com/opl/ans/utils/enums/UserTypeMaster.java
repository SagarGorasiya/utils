package com.opl.ans.utils.enums;

public enum UserTypeMaster {
	FUNDSEEKER(1l, "FundSeeker"), FUNDPROVIDER(2l, "Fund Provider"),
	ADMIN_PANEL(5l, "Admin Panel"),
	MASTER_ADMIN(101l, "Master Admin");

	private Long id;
	private String value;

	private UserTypeMaster(Long id, String value) {
		this.id = id;
		this.value = value;
	}

	public Long getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public static UserTypeMaster fromId(Long v) {
		for (UserTypeMaster c : UserTypeMaster.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}
}

package com.opl.ans.utils.enums;

public enum EduProposalStatus {
	
	COMPLETED(1, "Completed"), 
	SANCTIONED(2, "Sanctioned"), 
	DISBURSED(3, "Disbursed"),
	REJECT(4, "Reject"), 
	HOLD(5, "Hold"),
	HOLD_AFTER_SANCTIONED(6, "Hold After Sanction"), 
	REJECT_AFTER_SANCTIONED(7, "Reject After Sanction"), 
	PARTIAL_DISBURSED(8, "Partial Disburse"); 

	private Integer id;
	private String value;

	private EduProposalStatus(Integer id, String value) {
		this.id = id;
		this.value = value;
	}

	public Integer getId() {
		return id;
	}

	public String getValue() {
		return value;
	}

	public static EduProposalStatus fromId(Integer v) {
		for (EduProposalStatus c : EduProposalStatus.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static EduProposalStatus[] getAll() {
		return EduProposalStatus.values();
	}

}

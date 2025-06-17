package com.opl.ans.utils.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum LhdShglApplicantStage {
	CBDT(1, "CBDT"), 
	GSTIN(2, "Request for GSTIN"), 
	FETCH_GSTIN(3, "Fetch All GSTIN Details"),
	GSTIN_OTP(4, "Request for GSTIN OTP"), 
	GSTIN_VALIDATE_OTP(5, "Gst Validate OTP"),
	GSTIN_MISSING_MONTH_DATA(6, "Update gst Missing Month Data"), 
	PENNYDROP(7, "Bank verification"),
	BUERAU(8, "Buerau"), 
	LOAN_AND_OTHER_DETAILS(9, "Loan and other details"), 
	GET_BANK_OFFER(10, "Get bank offer"),
	SELECT_BANK_OFFER(12, "Select Bank offer"), 
	GET_BRANCH(13, "Get Branch"), 
	SELECT_BRANCH(14, "Select Branch"),
	COMPLETED(11, "Completed"), 
	CANCELLED(49, "Cancelled"), 
	APPLICATION_EXPIRE(50, "Application Expire");

	private Integer id;
	private String value;

	public static LhdShglApplicantStage fromId(Integer v) {
		for (LhdShglApplicantStage c : LhdShglApplicantStage.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static LhdShglApplicantStage[] getAll() {
		return LhdShglApplicantStage.values();
	}
}

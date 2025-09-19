package com.opl.ans.utils.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum LhdShglApplicantStage {

    CBDT(1, "CBDT","verifyCbdt","/save_cbdt"),
    GSTIN(2, "Request for GSTIN","getGstInDetails","/check-profile-mapping"),
    FETCH_GSTIN(3, "Fetch All GSTIN Details","getListOfGstInDetails","/fetch-application-data"),
    GSTIN_OTP(4, "Request for GSTIN OTP","getGstOtp","/requestOTP"),
    GSTIN_VALIDATE_OTP(5, "Gst Validate OTP","validateOtp","/getOTPForAuthToken"),
    GSTIN_MISSING_MONTH_DATA(6, "Update gst Missing Month Data","updateMissingMonthDetails","/saveDataForProjectedSalesGrowthData"),
    ALL_GSTIN_VERIFIED(7,"All Gstin Verified","checkAllGstInVerificationStatus","/proceed-gst"),
    PENNYDROP(8, "Bank verification","verifyBankAccount","/accountValidation/accountVerification"),
    BUERAU(9, "Buerau","verifyBureauDetails","/shgel/personalDetails/saveOrUpdate"),
    LOAN_AND_OTHER_DETAILS(10, "Loan and other details","updateLoanDetails","/shgel/submitLoanDetailsForBRE"),
    GET_BANK_OFFER(12, "Get bank offer","getBankOffer","/shgel/matches/calculateMatches"),
    SELECT_BANK_OFFER(13, "Select Bank offer","selectBankOffer","/shgel/matches/matchList"),
    GET_BRANCH(14, "Get Branch","getBranches","/get/branchListBasedOnCityOrStateOrOrgId"),
    SELECT_BRANCH(15, "Select Branch","branchSelection",""),
    COMPLETED(11, "Completed","getDigitalApprovalLetter",""),
    CANCELLED(49, "Cancelled","",""),
    APPLICATION_EXPIRE(50, "Application Expire","",""),
    UDHYAM(16, "UDHYAM verification", "verifyUdhyam", "/get-details"),
	GET_ALL_VALIDATIONS(16, "Get All Validations", "getAllValidations", "/getAllValidations/{businessType}");


	private Integer id;
	private String value;
	private String apiName;
	private String endpoint;

	public static LhdShglApplicantStage fromId(Integer v) {
		for (LhdShglApplicantStage c : LhdShglApplicantStage.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}
	
	public static LhdShglApplicantStage fromApiName(String v) {
		for (LhdShglApplicantStage c : LhdShglApplicantStage.values()) {
			if (c.apiName.equalsIgnoreCase(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static LhdShglApplicantStage[] getAll() {
		return LhdShglApplicantStage.values();
	}
}

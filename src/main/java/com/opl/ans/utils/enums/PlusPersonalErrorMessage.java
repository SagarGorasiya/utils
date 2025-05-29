package com.opl.ans.utils.enums;

public enum PlusPersonalErrorMessage {
	
	DEDUPE_API_INVALID_CREDENTIALS(101, "DEDUPE_API_INVALID_CREDENTIALS", "Error 101 – The entered  ID/Number was not found in our records. Please check and enter the correct ID/number.", ""),
	OTP_SERVICE_NOT_WORKING(102, "OTP_SERVICE_NOT_WORKING", "Error 102 - OTP service failure, Please try again after sometime or contact support",""),
	FUNCTIONAL_LIABILITY_API_COMMON_ERROR(103, "FUNCTIONAL_LIABILITY_API_COMMON_ERROR", "Error 103 - Existing Liability fetching failure, Please try again after sometime or contact support", "Error 103 - Existing Liability fetching failure."),
	CUSTOMER_DETAILS_CHECK_MANDATORY_DETAILS(104, "CUSTOMER_DETAILS_CHECK_MANDATORY_DETAILS", "Error 104 - Customer mandatory details are missing in the bank records. Please contact your base branch to update your details.", "104 - Customer mandatory details are missing in the bank records."),
	CUSTOMER_DETAILS_CHECK_KYC_COMPLIANT_FLAG(105, "CUSTOMER_DETAILS_CHECK_KYC_COMPLIANT_FLAG", "Error 105 - Dear Customer, your KYC status is non-compliant. To resume your journey, kindly update your KYC at your base branch.", "105 - KYC status is non-compliant."),
	FUNCTIONAL_LIABILITY_API_LOANSTATUS_MISMATCH(106, "FUNCTIONAL_LIABILITY_API_LOANSTATUS_MISMATCH", "Error 106 - Default status found in your existing credit facilities. As per bank policy, you are not eligible for a UCO Select Plus Loan. Please contact your branch for further assistance.", "106 - Default status has been found in CBS existing credit facilities."),
	FUNCTIONAL_LIABILITY_API_SCHMCODES_MISMATCH(107, "FUNCTIONAL_LIABILITY_API_SCHMCODES_MISMATCH", "Error 107 - You currently have an active PQPL or Select Plus Loan. As per bank policy, you are not eligible for a UCO Select Plus Loan. Please contact your branch for further assistance.", "107 - As per CBS record Borrower have an active PQPL or Select Plus Loan."),
	FUNCTIONAL_LIABILITY_API_APPLICABLE_LOAN_AMOUNT_MISMATCH(108, "FUNCTIONAL_LIABILITY_API_APPLICABLE_LOAN_AMOUNT_MISMATCH", "Error 108 - Based on your current UCO outstanding liability, you do not fall under the eligibility criteria for a UCO Select Plus Loan. Please contact your branch for further assistance.", "108 - Based on current UCO outstanding liability, boorower does not fall under the eligibility criteria for a UCO Select Plus Loan."),
	INCORRECT_MOBILE_NUMBER_FROM_CBS(109, "INCORRECT_MOBILE_NUMBER_FROM_CBS", "Error 109 - Incorrect mobile number found in the CBS record. Please contact your base branch to update your mobile number.", "No mobile number is registered against the entered Employee ID. Please contact the administrator."),
	CUSTOMER_DETAILS_FAILURE(110, "CUSTOMER_DETAILS_FAILURE", "Error 110 - Customer details fetching failure. plase try againg later or contact support", ""),
	FUNCTIONAL_LIABILITY_API_ACCOUNT_NOT_EXIST(111, "FUNCTIONAL_LIABILITY_API_ACCOUNT_NOT_EXIST", "Error 111 - Account does not exist", "Error 111 - Account does not exist"),
	FUNCTIONAL_LIABILITY_API_CUSTOMER_NOT_ACTIVE_ACCOUNT(112, "FUNCTIONAL_LIABILITY_API_CUSTOMER_NOT_ACTIVE_ACCOUNT", "Customer do not have any active loan", "Customer do not have any active loan"),
	CIBIL_HARD_PING_API_ERROR(201, "CIBIL_HARD_PING_API_ERROR", "Error 201 - Error in Bureau hit, Please try again after sometime or contact support", "Error 201 - Error in Bureau hit."),
	CIBIL_CHARGES_COLLECTION_API_FAIL_STATUS(202, "CIBIL_CHARGES_COLLECTION_API_FAIL_STATUS", "Error 202 : CIBIL charges detail not fetched, Please try again after sometime or contact your base branch.", "Error 202 : CIBIL charges detail not fetched."),
	MAXIMUM_LOGIN_ATTEMPTS(505, "MAXIMUM_LOGIN_ATTEMPTS", "Error 505 - You have reached maximum login attempts. Please try again next day or contact support.", ""),
	LOAN_ACCOUNT_OPENING_FAILED(601, "LOAN_ACCOUNT_OPENING_FAILED", "Error 601 - Loan account opening failed. Please try again after sometime or contact support", "Error 601 - Loan account opening failed. Please try again after sometime or contact support"),
	DISBURSEMENT_IS_PENDING(602, "DISBURSEMENT_IS_PENDING", "Error 602 -  Disbursement Details failed. Please try again after sometime or contact support", "Error 602 -  Disbursement Details failed. Please try again after sometime or contact support"),
	DO_NOT_PROCEED_FURTHER(1000, "DO_NOT_PROCEED_FURTHER", "", ""),
	APPLICATION_HAS_ENCOUNTERED_ERROR(1001, "APPLICATION_HAS_ENCOUNTERED_ERROR", "The application has encountered some error, please try after some time !!", "The application has encountered some error, please try after some time !!"),
	EMPLOYEE_ID_IS_INVALID_OR_NOT_REGISTERED(1003, "EMPLOYEE_ID_IS_INVALID_OR_NOT_REGISTERED", "The entered Employee ID is invalid or not registered. Please contact the administrator.", "The entered Employee ID is invalid or not registered. Please contact the administrator."),
	NESL_ESTAMP_NOT_AVAIL(2001,"NESL_ESTAMP_NOT_AVAIL","","NESL e-Stamp is not available in the borrower's state. Please initiate physical sign and stamp on the agreement manually and confirm the e-mandate details during due diligence."),
	OTHER_BANK_ACC_EMANDATE(2002,"OTHER_BANK_ACC_EMANDATE","","Borrower has selected a repayment account with a bank other than UCO Bank. Please confirm the e-mandate details during due diligence."),
	NESL_ESTAMP_NOT_AVAIL_AND_OTHER_BANK_ACC_EMANDATE(2003,"NESL_ESTAMP_NOT_AVAIL_AND_OTHER_BANK_ACC_EMANDATE","","NESL e-Stamp is not available in the borrower's state. Please initiate physical sign and stamp on the agreement manually and confirm the e-mandate details during due diligence."),
	MISMATCH_NESL_BORRWER_DETAILS(2004,"MISMATCH_NESL_BORRWER_DETAILS","","Mismatch found between borrower details and NESL e-sign data. Please review it and also confirm the e-mandate details during due diligence."),
	SAVING_LOAN_ACCOUNT_IS_NULL_HEAD(2005,"SAVING_LOAN_ACCOUNT_IS_NULL_HEAD","","Borrower has operative account with another bank. Please confirm the e-mandate details during due diligence.");
	;
	
	private Integer id;
	private String errorName;
	private String borrowerErrorMessage;
	private String bankerErrorMessage;
	
	private PlusPersonalErrorMessage(Integer id, String errorName, String borrowerErrorMessage, String bankerErrorMessage) {
		this.id = id;
		this.errorName = errorName;
		this.borrowerErrorMessage = borrowerErrorMessage;
		this.bankerErrorMessage = bankerErrorMessage;
	}

	public Integer getId() {
		return id;
	}

	public String getErrorName() {
		return errorName;
	}

	public String getBorrowerErrorMessage() {
		return borrowerErrorMessage;
	}

	public String getBankerErrorMessage() {
		return bankerErrorMessage;
	}
	
	public static PlusPersonalErrorMessage getById(Integer id) {
		for(PlusPersonalErrorMessage p : PlusPersonalErrorMessage.values()) {
			if(p.id.equals(id)) {
				return p;
			}
		}
		throw new IllegalArgumentException(id != null ? id.toString() : null);
	}

}

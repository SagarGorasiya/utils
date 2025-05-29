package com.opl.ans.utils.enums;

public enum PlusPersonalErrorMessageHeading {

	NESL_ESTAMP_NOT_AVAIL_HEAD(1,PlusPersonalErrorMessage.NESL_ESTAMP_NOT_AVAIL.getId(),"NESL E-Stamp Not Available"),
	OTHER_BANK_ACC_EMANDATE_HEAD(2,PlusPersonalErrorMessage.OTHER_BANK_ACC_EMANDATE.getId(),"Borrower Selected Other Bank Account for E-Mandate"),
	NESL_ESTAMP_NOT_AVAIL_AND_OTHER_BANK_ACC_EMANDATE_HEAD(3,PlusPersonalErrorMessage.NESL_ESTAMP_NOT_AVAIL_AND_OTHER_BANK_ACC_EMANDATE.getId(),"NESL e-stamp is not available in the borrower's state, and the borrower has selected a bank account other than UCO Bank for repayment"),
	MISMATCH_NESL_BORROWER_DETAILS_HEAD(4,PlusPersonalErrorMessage.MISMATCH_NESL_BORRWER_DETAILS.getId(),"Mismatch in Borrower Details"),
	SAVING_LOAN_ACCOUNT_IS_NULL_HEAD(5,PlusPersonalErrorMessage.SAVING_LOAN_ACCOUNT_IS_NULL_HEAD.getId(),"Borrower has operative account with another bank");
	;
	
	private Integer id;
	private Integer plusPersonalErrorMessageId;
	private String heading;
	
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getPlusPersonalErrorMessageId() {
		return plusPersonalErrorMessageId;
	}
	public void setPlusPersonalErrorMessageId(Integer plusPersonalErrorMessageId) {
		this.plusPersonalErrorMessageId = plusPersonalErrorMessageId;
	}
	public String getHeading() {
		return heading;
	}
	public void setHeading(String heading) {
		this.heading = heading;
	}
	private PlusPersonalErrorMessageHeading(Integer id, Integer plusPersonalErrorMessageId, String heading) {
		this.id = id;
		this.plusPersonalErrorMessageId = plusPersonalErrorMessageId;
		this.heading = heading;
	}
	
	
	
}

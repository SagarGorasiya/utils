package com.opl.ans.utils.common;



import lombok.Data;

@Data
public class AuditRequest {
	
	private Long applicationId;
	private Long profileId;
	private String referenceId;
	private Long auditId;
	private Long businessType;
}

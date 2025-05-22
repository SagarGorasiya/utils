package com.opl.ans.utils.common;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AuditCbsRequest {
	private String referenceId;
	private ApiCBSDataRequest apiCBSDataRequest;
	private Object requestData;
}

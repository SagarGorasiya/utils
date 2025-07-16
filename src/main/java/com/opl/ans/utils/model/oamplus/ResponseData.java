package com.opl.ans.utils.model.oamplus;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResponseData {
	
	private String referenceId;
	private String statusMessage;
	private String statusCode;
	private String requestId;
	@JsonProperty(value = "execURL")
	private String execURL;
	private Long sessionId;
	@JsonProperty(value = "result")
	private Result result;
	@JsonProperty(value = "data")
	private Result data;
	
	@JsonProperty("STATUS")
	public List<CGTMSEStatus> CGTMSEStatus;

}

package com.opl.ans.utils.model.oamplus;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.ToString;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@ToString
public class CGTMSEStatus {
	@JsonProperty("ITPAN")
	public String pan;

	@JsonProperty("ELIGIBILITYSTATUS")
	public String eligibilityStatus;

	@JsonProperty("ELIGIBILITYAMT")
	public String eligibilityAmt;

	@JsonProperty("STATUS")
	public String status;
}

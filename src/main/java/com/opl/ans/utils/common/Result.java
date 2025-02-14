package com.opl.ans.utils.common;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Result {
	
	private String panStatusCode;
	private String panStatus;
	private Boolean nameMatch;
	private Boolean dobMatch;
}

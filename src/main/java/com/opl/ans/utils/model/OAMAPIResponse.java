package com.opl.ans.utils.model;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(Include.NON_NULL)
public class OAMAPIResponse implements Serializable {

	private static final long serialVersionUID = 1L;

	private String referenceId;
	private Integer status;
	private String message;

	public OAMAPIResponse(Integer status, String message) {
		super();
		this.status = status;
		this.message = message;
	}

}

package com.opl.ans.utils.common;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.opl.ans.utils.common.OPLUtils.MediaType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiCBSDataRequest implements Serializable {
	private static final long serialVersionUID = 1L;

	@JsonProperty("url-link")
	private String urlLink;

	@JsonProperty("media-type")
	private MediaType mediaType;

	@JsonProperty("request-method")
	private RequestMethod requestMethod;

	@JsonProperty("connect-timeout")
	private Integer connectTimeout;

	@JsonProperty("header-property")
	private List<HeaderProperty> headerPropertyList = Collections.emptyList();

	@JsonProperty("call-method")
	private Integer callMethod;

	@JsonProperty("is-ssl-skip")
	private Boolean isSslSkip;

	public ApiCBSDataRequest() {
		super();
		this.connectTimeout = 60;
	}
}

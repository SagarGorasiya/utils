package com.opl.ans.utils.common;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PanRequestOam extends AuditRequest{
	private String panNumber;
	private String name;
	private String dob;
	private Boolean panStatus;
}

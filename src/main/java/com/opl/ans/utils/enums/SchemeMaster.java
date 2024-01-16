package com.opl.ans.utils.enums;

import java.util.ArrayList;
import java.util.List;

/**
 * @author hitesh.suthar
 *
 */
public enum SchemeMaster {

	PRADHAN_MANTRI_MUDRA_YOJNA(9L, 4L, "Pradhan Mantri MUDRA Yojna", "PMMY", 1),
	STANDUP_INDIA(13L, 4L, "Stand Up India Scheme", "SUIS", 1),
	SOLAR_ROOF_TOP(18L, 10L, "Roof Top Solar Installation Financing", "SOLAR", 15);

	private final Long id;
	private final Long loanMasterId;
	private final String name;
	private final String shortName;
	private final Integer bussinessTypeId;

	private SchemeMaster(Long id, Long loanMasterId, String name, String shortName, Integer bussinessTypeId) {
		this.id = id;
		this.loanMasterId = loanMasterId;
		this.name = name;
		this.shortName = shortName;
		this.bussinessTypeId = bussinessTypeId;
	}

	public Long getId() {
		return id;
	}

	public Long getLoanMasterId() {
		return loanMasterId;
	}

	public String getName() {
		return name;
	}

	public String getShortName() {
		return shortName;
	}

	public Integer getBussinessTypeId() {
		return bussinessTypeId;
	}

	public static SchemeMaster getById(Long v) {

		for (SchemeMaster c : SchemeMaster.values()) {
			if (c.id.equals(v)) {
				return c;
			}
		}
		
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}
	public static SchemeMaster getByCode(String v) {
		for (SchemeMaster c : SchemeMaster.values()) {
			if (c.shortName.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

	public static SchemeMaster[] getAll() {
		return SchemeMaster.values();
	}

	public static List<SchemeMaster> getAllByLoanId(Long loanTypeId) {
		List<SchemeMaster> list = new ArrayList<>();
		for (SchemeMaster c : SchemeMaster.values()) {
			if (c.loanMasterId.equals(loanTypeId)) {
				list.add(c);
			}
		}
		return list;
	}

	public static Long getLoanIdFromScheme(Long schemeId) {
		for (SchemeMaster c : SchemeMaster.values()) {
			if (c.id.equals(schemeId)) {
				return c.getLoanMasterId();
			}
		}
		return null;
	}
	
	public static SchemeMaster getByLoanMasterId(Long v) {
		for (SchemeMaster c : SchemeMaster.values()) {
			if (c.loanMasterId.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v != null ? v.toString() : null);
	}

}

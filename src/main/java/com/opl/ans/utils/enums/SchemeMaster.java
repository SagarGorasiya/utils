package com.opl.ans.utils.enums;

/**
 * @author hitesh.suthar
 *
 */
public enum SchemeMaster {

	CENTRAL_SECTOR_INTEREST_SUBSIDY(1L, 8L, "Central Sector Interest Subsidy", "CSIS"),
	PADHO_PRADESH(2L, 8L, "Padho Pardesh", ""),
	DR_AMBEDKAR_CENTRAL_SECTOR_SCHEME(3L, 8L, "Dr. Ambedkar Central Sector Scheme", ""),
	PRADHAN_MANTRI_AWAS_YOJANA(4L, 3L, "Pradhan Mantri Awas Yojana", ""),
	PRIME_MINISTER_EMPLOYMENT_GENERATION_PROGRAMME(5L, 6L, "Prime Minister's Employment Generation Programme", "PMEGP"),
	AGRICLINICS_AGRIBUSINESS_CENTERS_SCHEME(6L, 6L, "Agriclinics And Agribusiness Centers Scheme", "ACABC"),
	AGRICULTURAL_MARKETING_INFRASTRUCTURE(7L, 6L, "Agricultural Marketing Infrastructure", "AMI"),
	WEAVER_CREDIT_CARD(8L, 4L, "Star Weaver Mudra Scheme", "SWMC");

	private final Long id;
	private final Long loanMasterId;
	private final String name;
	private final String shortName;

	private SchemeMaster(Long id, Long loanMasterId, String name, String shortName) {
		this.id = id;
		this.loanMasterId = loanMasterId;
		this.name = name;
		this.shortName = shortName;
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

	public static SchemeMaster getById(Long id) {
		switch (id.intValue()) {
		case 1:
			return CENTRAL_SECTOR_INTEREST_SUBSIDY;
		case 2:
			return PADHO_PRADESH;
		case 3:
			return DR_AMBEDKAR_CENTRAL_SECTOR_SCHEME;
		case 4:
			return PRADHAN_MANTRI_AWAS_YOJANA;
		case 5:
			return PRIME_MINISTER_EMPLOYMENT_GENERATION_PROGRAMME;
		case 6:
			return AGRICLINICS_AGRIBUSINESS_CENTERS_SCHEME;
		case 7:
			return AGRICULTURAL_MARKETING_INFRASTRUCTURE;
		case 8:
			return WEAVER_CREDIT_CARD;
		default:
			return null;
		}
	}

	public static SchemeMaster[] getAll() {
		return SchemeMaster.values();

	}

}

package com.opl.ans.utils.enums;

/**
 * @author hitesh.suthar
 *
 */
public enum SchemeMaster {

	CENTRAL_SECTOR_INTEREST_SUBSIDY(1L, 8L, "Central Sector Interest Subsidy", "CSIS",9),
	PADHO_PRADESH(2L, 8L, "Padho Pardesh", "",9),
	DR_AMBEDKAR_CENTRAL_SECTOR_SCHEME(3L, 8L, "Dr. Ambedkar Central Sector Scheme", "",9),
	PRADHAN_MANTRI_AWAS_YOJANA(4L, 3L, "Pradhan Mantri Awas Yojana", "",5),
	PRIME_MINISTER_EMPLOYMENT_GENERATION_PROGRAMME(5L, 6L, "Prime Minister's Employment Generation Programme", "PMEGP",0),
	AGRICLINICS_AGRIBUSINESS_CENTERS_SCHEME(6L, 6L, "Agri Clinics And Agri Business Centers Scheme", "ACABC",11),
	AGRICULTURAL_MARKETING_INFRASTRUCTURE(7L, 6L, "Agricultural Marketing Infrastructure", "AMI",11),
	WEAVER_CREDIT_CARD(8L, 4L, "Star Weaver Mudra Scheme", "SWMC",1),
	PRADHAN_MANTRI_MUDRA_YOJNA(9L, 4L, "Pradhan Mantri MUDRA Yojna", "PMMY", 1),
	PM_SVANIDHI(10L, 4L, "Pradhan Mantri Street Vendor Aatmanirbhar Nidhi Scheme", "PM SVANidhi", 1),
	DEENDAYAL_ANTYODAYA_YOJANA_NATIONAL_URBAN_LIVELIHOODS_MISSION(11L, 5L, "Deendayal Antyodaya Yojana - National Urban Livelihoods Mission", "DAY-NULM", 12),
	SELF_EMPLOYMENT_SCHEME_FOR_REHABILITATION_OF_MANUAL_SCAVENGERS(12L, 5L, "Self Employment Scheme for Rehabilitation of Manual Scavengers", "SRMS", 12);

	private final Long id;
	private final Long loanMasterId;
	private final String name;
	private final String shortName;
	private final Integer bussinessTypeId;

	private SchemeMaster(Long id, Long loanMasterId, String name, String shortName,Integer bussinessTypeId) {
		this.id = id;
		this.loanMasterId = loanMasterId;
		this.name = name;
		this.shortName = shortName;
		this.bussinessTypeId=bussinessTypeId;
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
		case 9:
			return PRADHAN_MANTRI_MUDRA_YOJNA;
		case 10:
			return PM_SVANIDHI;
		case 11:
			return DEENDAYAL_ANTYODAYA_YOJANA_NATIONAL_URBAN_LIVELIHOODS_MISSION;
		default:
			return null;
		}
	}
	
	public static SchemeMaster[] getAll() {
		return SchemeMaster.values();

	}

}

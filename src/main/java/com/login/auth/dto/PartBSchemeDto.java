package com.login.auth.dto;

public class PartBSchemeDto {
	
	private String industryDesc;
    private String pincode;
    private String pmvbryRegStarted;
    private String ecrAug;
    private Long totBaselineEmps;
    private Long newJoinee;
    private Long reJoinee;
    
    public PartBSchemeDto() {}
    
	public PartBSchemeDto(String industryDesc, String pincode, String pmvbryRegStarted, String ecrAug,
			Long totBaselineEmps, Long newJoinee, Long reJoinee) {
		super();
		this.industryDesc = industryDesc;
		this.pincode = pincode;
		this.pmvbryRegStarted = pmvbryRegStarted;
		this.ecrAug = ecrAug;
		this.totBaselineEmps = totBaselineEmps;
		this.newJoinee = newJoinee;
		this.reJoinee = reJoinee;
	}

	public String getIndustryDesc() {
		return industryDesc;
	}

	public void setIndustryDesc(String industryDesc) {
		this.industryDesc = industryDesc;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getPmvbryRegStarted() {
		return pmvbryRegStarted;
	}

	public void setPmvbryRegStarted(String pmvbryRegStarted) {
		this.pmvbryRegStarted = pmvbryRegStarted;
	}

	public String getEcrAug() {
		return ecrAug;
	}

	public void setEcrAug(String ecrAug) {
		this.ecrAug = ecrAug;
	}

	public Long getTotBaselineEmps() {
		return totBaselineEmps;
	}

	public void setTotBaselineEmps(Long totBaselineEmps) {
		this.totBaselineEmps = totBaselineEmps;
	}

	public Long getNewJoinee() {
		return newJoinee;
	}

	public void setNewJoinee(Long newJoinee) {
		this.newJoinee = newJoinee;
	}

	public Long getReJoinee() {
		return reJoinee;
	}

	public void setReJoinee(Long reJoinee) {
		this.reJoinee = reJoinee;
	}
    
    

}

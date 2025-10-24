package com.login.auth.dto;

public class IndustryWiseNewReJoineeUANDTO {

    private String industryDesc;
    private Long newJoinee;
    private Long reJoinee;

    public IndustryWiseNewReJoineeUANDTO() {
    }

	public IndustryWiseNewReJoineeUANDTO(String industryDesc, Long newJoinee, Long reJoinee) {
		super();
		this.industryDesc = industryDesc;
		this.newJoinee = newJoinee;
		this.reJoinee = reJoinee;
	}

	public String getIndustryDesc() {
		return industryDesc;
	}

	public void setIndustryDesc(String industryDesc) {
		this.industryDesc = industryDesc;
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

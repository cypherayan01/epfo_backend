package com.login.auth.dto;


public class AgeWiseEnrollmentDTO {
	
    private String ageSlab;
    private Long totalEnrollments;
    private Double sharePercent;
    
    public AgeWiseEnrollmentDTO() {
		
	}
    
    public AgeWiseEnrollmentDTO(String ageSlab, Long totalEnrollments, Double sharePercent) {
		super();
		this.ageSlab = ageSlab;
		this.totalEnrollments = totalEnrollments;
		this.sharePercent = sharePercent;
	}
    
	public String getAgeSlab() {
		return ageSlab;
	}
	public void setAgeSlab(String ageSlab) {
		this.ageSlab = ageSlab;
	}
	public Long getTotalEnrollments() {
		return totalEnrollments;
	}
	public void setTotalEnrollments(Long totalEnrollments) {
		this.totalEnrollments = totalEnrollments;
	}
	public Double getSharePercent() {
		return sharePercent;
	}
	public void setSharePercent(Double sharePercent) {
		this.sharePercent = sharePercent;
	}
	
    
	
    
}

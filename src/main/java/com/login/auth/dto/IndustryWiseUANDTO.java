package com.login.auth.dto;

public class IndustryWiseUANDTO {

    private String industryDesc;
    private Long totalUans;
    private Double percentShare;

    public IndustryWiseUANDTO() {
    }

    public IndustryWiseUANDTO(String industryDesc, Long totalUans, Double percentShare) {
        this.industryDesc = industryDesc;
        this.totalUans = totalUans;
        this.percentShare = percentShare;
    }

    public String getIndustryDesc() {
        return industryDesc;
    }

    public void setIndustryDesc(String industryDesc) {
        this.industryDesc = industryDesc;
    }

    public Long getTotalUans() {
        return totalUans;
    }

    public void setTotalUans(Long totalUans) {
        this.totalUans = totalUans;
    }

    public Double getPercentShare() {
        return percentShare;
    }

    public void setPercentShare(Double percentShare) {
        this.percentShare = percentShare;
    }
}

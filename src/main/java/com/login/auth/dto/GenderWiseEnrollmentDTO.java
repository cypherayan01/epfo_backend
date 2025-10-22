package com.login.auth.dto;

public class GenderWiseEnrollmentDTO {

    private String genderCategory;
    private Long totalUans;
    private Double percentShare;

    public GenderWiseEnrollmentDTO() {}

    public GenderWiseEnrollmentDTO(String genderCategory, Long totalUans, Double percentShare) {
        this.genderCategory = genderCategory;
        this.totalUans = totalUans;
        this.percentShare = percentShare;
    }

    public String getGenderCategory() {
        return genderCategory;
    }

    public void setGenderCategory(String genderCategory) {
        this.genderCategory = genderCategory;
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

package com.login.auth.dto;

public class MapDTO {
	
	private String label;
    private Long value;

    public MapDTO(String label, Long value) {
        this.label = label;
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public Long getValue() {
        return value;
    }
}

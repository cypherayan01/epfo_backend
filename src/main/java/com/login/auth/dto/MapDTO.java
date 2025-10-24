package com.login.auth.dto;

public class MapDTO {
	
	private String id;
    private Long value;

    public MapDTO(String id, Long value) {
        this.id = id;
        this.value = value;
    }

    public String getId() {
        return id;
    }

    public Long getValue() {
        return value;
    }
}

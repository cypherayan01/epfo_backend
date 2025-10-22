package com.login.auth.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "sector_master")
public class Sector  {

	@Id
	private Long id;
	private String sector;
	
	public Sector() {}
	
	public Sector(Long id, String sector) {
		super();
		this.id = id;
		this.sector = sector;
	}
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	
	
	
	
}

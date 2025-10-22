package com.login.auth.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "gender_master")
public class Gender  {

	@Id
	private Long id;
	private String gender;
	
	public Gender() {
		
	}
	
	
	public Gender(Long id, String gender) {
		super();
		this.id = id;
		this.gender = gender;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	
}

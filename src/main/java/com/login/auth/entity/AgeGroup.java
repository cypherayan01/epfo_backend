package com.login.auth.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "age_group_master")
public class AgeGroup  {

	@Id
	private Long id;
	private String age_group;
	
	public AgeGroup() {
		
	}
	
	public AgeGroup(Long id, String age_group) {
		super();
		this.id = id;
		this.age_group = age_group;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getAge_group() {
		return age_group;
	}
	public void setAge_group(String age_group) {
		this.age_group = age_group;
	}
	
	
}

package com.login.auth.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.login.auth.entity.DimDistrictMap;

public interface DimDistrictRepository extends JpaRepository<DimDistrictMap, String> {
	
	List<DimDistrictMap> findByStateId(String stateId); 

}

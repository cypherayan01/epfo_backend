package com.login.auth.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login.auth.entity.AgeGroup;
import com.login.auth.entity.DimDistrictMap;
import com.login.auth.entity.DimStateMap;
import com.login.auth.entity.Gender;
import com.login.auth.entity.Sector;
import com.login.auth.repository.AgeGroupRepository;
import com.login.auth.repository.DimDistrictRepository;
import com.login.auth.repository.DimStateRepository;
import com.login.auth.repository.GenderRepository;
import com.login.auth.repository.SectorRepository;

@RestController
@RequestMapping("/comm")
public class CommController {
	
	@Autowired
	SectorRepository sectorRepository;
	
	@Autowired
	GenderRepository genderRepository;
	
	@Autowired
	AgeGroupRepository ageGroupRepository;
	
	@Autowired
	DimStateRepository dimStateRepository;
	
	@Autowired
	DimDistrictRepository dimDistrictRepository;
	

	@GetMapping("/sectors")
	public List<Sector> getSetors(Principal principal) {
		return sectorRepository.findAll();
	}
	
	@GetMapping("/genders")
	public List<Gender> getGenders(Principal principal) {
		return genderRepository.findAll();
	}
	
	@GetMapping("/age-groups")
	public List<AgeGroup> getAgeGroupss(Principal principal) {
		return ageGroupRepository.findAll();
	}
	
	@GetMapping("/states")
	public List<DimStateMap> getStates(Principal principal) {
		return dimStateRepository.findAll();
	}
	
	@GetMapping("/districts")
	public List<DimDistrictMap> getDistricts(@RequestParam(required = true) String stateId,Principal principal) {
		return dimDistrictRepository.findByStateId(stateId);
	}
}

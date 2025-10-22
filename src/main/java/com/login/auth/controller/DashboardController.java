package com.login.auth.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login.auth.dto.AgeWiseEnrollmentDTO;
import com.login.auth.dto.GenderWiseEnrollmentDTO;
import com.login.auth.dto.IndustryWiseUANDTO;
import com.login.auth.dto.MapDTO;
import com.login.auth.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {
	
	@Autowired
    private DashboardService dashboardService;
	
	
	//age wise enrollment ratio
    @GetMapping("/age-wise")
    public List<AgeWiseEnrollmentDTO> getAgeWiseEnrollment(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getAgeWiseEnrollment(stateId,sectorId,ageGroupId,genderId);
    }
    
  //GENDER DISTRIBUTION OF UANS
    @GetMapping("/gender-wise")
    public List<GenderWiseEnrollmentDTO> getGenderWiseEnrollment(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getGenderWiseEnrollment(stateId,sectorId,ageGroupId,genderId);
    }
    
  //industry wise un generation
    @GetMapping("/industry-wise")
    public List<IndustryWiseUANDTO> getIndustryWiseUAN(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getIndustryWiseUAN(stateId,sectorId,ageGroupId,genderId);
    }
    
  //industry wise distribution of ESTABLISHMENT by month
    @GetMapping("/industry-wise-distribution")
    public List<IndustryWiseUANDTO> getIndustryWiseDistribution(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getIndustryWiseDistribution(stateId,sectorId,ageGroupId,genderId);
    }
    
  //part A age wise enrollment ratio
    @GetMapping("/age-wise-emp")
    public List<AgeWiseEnrollmentDTO> getPartAAgeWiseEnrollment(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getPartAAgeWiseEnrollment(stateId,sectorId,ageGroupId,genderId);
    }
    
  //part A GENDER DISTRIBUTION OF UANS
    @GetMapping("/gender-wise-emp")
    public List<GenderWiseEnrollmentDTO> getPartAGenderWiseEnrollment(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getPartAGenderWiseEnrollment(stateId,sectorId,ageGroupId,genderId);
    }
    
  //part A industry wise un generation
    @GetMapping("/industry-wise-emp")
    public List<IndustryWiseUANDTO> getPartAIndustryWiseUAN(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getPartAIndustryWiseUAN(stateId,sectorId,ageGroupId,genderId);
    }
    
  //part A industry wise distribution of ESTABLISHMENT by month
    @GetMapping("/industry-wise-distribution-emp")
    public List<IndustryWiseUANDTO> getPartAIndustryWiseDistribution(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getIndustryWiseDistribution(stateId,sectorId,ageGroupId,genderId);
    }
    
    
  //state-wise-new-employees
    @GetMapping("/state-wise-new-employees")
    public List<MapDTO> getStateWiseNewEmployees(           
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getStateWiseNewEmployees(sectorId,ageGroupId,genderId);
    }
    
  //district-wise-new-employees
    @GetMapping("/district-wise-new-employees")
    public List<MapDTO> getDistrictWiseNewEmployees(
            @RequestParam(required = true) String stateId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getDistrictWiseNewEmployees(stateId,sectorId,ageGroupId,genderId);
    }
    
  //State-wise Employee Registration under PMBVRY
    @GetMapping("/state-wise-registration-pmbvry")
    public List<MapDTO> getStateWiseEmployeeRegistrationPMBVRY(           
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getStateWiseEmployeeRegistrationPMBVRY(sectorId,ageGroupId,genderId);
    }
    
  //district-wise Employee Registration under PMBVRY
    @GetMapping("/district-wise-registration-pmbvry")
    public List<MapDTO> getDistrictWiseEmployeeRegistrationPMBVRY(
            @RequestParam(required = true) String stateId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getDistrictWiseEmployeeRegistrationPMBVRY(stateId,sectorId,ageGroupId,genderId);
    }

	
}

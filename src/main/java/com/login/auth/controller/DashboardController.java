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
import com.login.auth.dto.IndustryWiseNewReJoineeUANDTO;
import com.login.auth.dto.IndustryWiseUANDTO;
import com.login.auth.dto.MapDTO;
import com.login.auth.dto.PartBSchemeDto;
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
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getAgeWiseEnrollment(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //GENDER DISTRIBUTION OF UANS
    @GetMapping("/gender-wise")
    public List<GenderWiseEnrollmentDTO> getGenderWiseEnrollment(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getGenderWiseEnrollment(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //industry wise un generation
    @GetMapping("/industry-wise")
    public List<IndustryWiseNewReJoineeUANDTO> getIndustryWiseUAN(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getIndustryWiseUAN(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //industry wise distribution of ESTABLISHMENT by month
    @GetMapping("/industry-wise-distribution")
    public List<IndustryWiseUANDTO> getIndustryWiseDistribution(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getIndustryWiseDistribution(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //part A age wise enrollment ratio
    @GetMapping("/age-wise-emp")
    public List<AgeWiseEnrollmentDTO> getPartAAgeWiseEnrollment(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getPartAAgeWiseEnrollment(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //part A GENDER DISTRIBUTION OF UANS
    @GetMapping("/gender-wise-emp")
    public List<GenderWiseEnrollmentDTO> getPartAGenderWiseEnrollment(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getPartAGenderWiseEnrollment(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //part A industry wise un generation
    @GetMapping("/industry-wise-emp")
    public List<IndustryWiseUANDTO> getPartAIndustryWiseUAN(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getPartAIndustryWiseUAN(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //part A industry wise distribution of ESTABLISHMENT by month
    @GetMapping("/industry-wise-distribution-emp")
    public List<IndustryWiseUANDTO> getPartAIndustryWiseDistribution(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getIndustryWiseDistribution(stateId,distId,sectorId,ageGroupId,genderId);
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
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getDistrictWiseNewEmployees(stateId,distId,sectorId,ageGroupId,genderId);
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
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getDistrictWiseEmployeeRegistrationPMBVRY(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //district-wise pincode
    @GetMapping("/district-wise-pincode")
    public List<String> getDistrictWisePincode(
            @RequestParam(required = true) String stateId,
            @RequestParam(required = true) String distId,            
            Principal principal) {
    	    	
        return dashboardService.getDistrictWisePincode(stateId,distId);
    }
    
  //get-total emp
    @GetMapping("/get-total-emp")
    public Long getTotalNewEmployees(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getTotalNewEmployees(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //get-total-ecr-submited
    @GetMapping("/get-total-ecr-submited")
    public Long getTotalEcrSubmited(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getTotalEcrSubmited(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //get-reg-started
    @GetMapping("/get-reg-started")
    public Long getRegStarted(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getRegStarted(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //get-total-emp-under-scheme
    @GetMapping("/get-total-emp-under-scheme")
    public Long getTotalEmpUnderScheme(
            @RequestParam(required = false) String stateId,
            @RequestParam(required = false) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getTotalEmpUnderScheme(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
  //part-b-district-details
    @GetMapping("/part-b-district-details")
    public List<PartBSchemeDto> getPartBDistrictDetails(
            @RequestParam(required = true) String stateId,
            @RequestParam(required = true) String distId,
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long ageGroupId,
            @RequestParam(required = false) Long genderId,
            Principal principal) {
    	    	
        return dashboardService.getPartBDistrictDetails(stateId,distId,sectorId,ageGroupId,genderId);
    }
	
}

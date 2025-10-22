package com.login.auth.service;

import com.login.auth.dto.AgeWiseEnrollmentDTO;
import com.login.auth.dto.GenderWiseEnrollmentDTO;
import com.login.auth.dto.IndustryWiseUANDTO;
import com.login.auth.dto.MapDTO;
import com.login.auth.repository.DashboardRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

	@Autowired
    private DashboardRepository dashboardRepository;

    public List<AgeWiseEnrollmentDTO> getAgeWiseEnrollment(String stateId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findAgeWiseEnrollmentFiltered(stateId,sectorId,ageGroupId,genderId);
    }
    
    public List<GenderWiseEnrollmentDTO> getGenderWiseEnrollment(String stateId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findGenderWiseEnrollmentFiltered(stateId,sectorId,ageGroupId,genderId);
    }
    
    public List<IndustryWiseUANDTO> getIndustryWiseUAN(String stateId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findIndustryWiseUanFiltered(stateId,sectorId,ageGroupId,genderId);
    }
    
    public List<IndustryWiseUANDTO> getIndustryWiseDistribution(String stateId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findIndustryWiseDistributionFiltered(stateId,sectorId,ageGroupId,genderId);
    }
    // PartA
    public List<AgeWiseEnrollmentDTO> getPartAAgeWiseEnrollment(String stateId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findPartAAgeWiseEnrollmentFiltered(stateId,sectorId,ageGroupId,genderId);
    }
    
    public List<GenderWiseEnrollmentDTO> getPartAGenderWiseEnrollment(String stateId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findPartAGenderWiseEnrollmentFiltered(stateId,sectorId,ageGroupId,genderId);
    }
    
    public List<IndustryWiseUANDTO> getPartAIndustryWiseUAN(String stateId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findPartAIndustryWiseUanFiltered(stateId,sectorId,ageGroupId,genderId);
    }
    
    public List<IndustryWiseUANDTO> getPartAIndustryWiseDistribution(String stateId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findPartAIndustryWiseDistributionFiltered(stateId,sectorId,ageGroupId,genderId);
    }
    //map
    public List<MapDTO> getStateWiseNewEmployees(Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findStateWiseNewEmployeesFiltered(sectorId,ageGroupId,genderId);
    }
    
    public List<MapDTO> getDistrictWiseNewEmployees(String stateId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findDistrictWiseNewEmployeesFiltered(stateId,sectorId,ageGroupId,genderId);
    }
    
    public List<MapDTO> getStateWiseEmployeeRegistrationPMBVRY(Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findStateWiseEmployeeRegistrationPMBVRYFiltered(sectorId,ageGroupId,genderId);
    }
    
    public List<MapDTO> getDistrictWiseEmployeeRegistrationPMBVRY(String stateId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findDistrictWiseEmployeeRegistrationPMBVRYFiltered(stateId,sectorId,ageGroupId,genderId);
    }
    
    
}

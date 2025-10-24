package com.login.auth.service;

import com.login.auth.dto.AgeWiseEnrollmentDTO;
import com.login.auth.dto.GenderWiseEnrollmentDTO;
import com.login.auth.dto.IndustryWiseNewReJoineeUANDTO;
import com.login.auth.dto.IndustryWiseUANDTO;
import com.login.auth.dto.MapDTO;
import com.login.auth.dto.PartBSchemeDto;
import com.login.auth.repository.DashboardRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

	@Autowired
    private DashboardRepository dashboardRepository;

    public List<AgeWiseEnrollmentDTO> getAgeWiseEnrollment(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findAgeWiseEnrollmentFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public List<GenderWiseEnrollmentDTO> getGenderWiseEnrollment(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findGenderWiseEnrollmentFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public List<IndustryWiseNewReJoineeUANDTO> getIndustryWiseUAN(String stateId,String distId,Long sectorId,  Long ageGroupId, Long genderId) {
        return dashboardRepository.findIndustryWiseUanFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public List<IndustryWiseUANDTO> getIndustryWiseDistribution(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findIndustryWiseDistributionFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    // PartA
    public List<AgeWiseEnrollmentDTO> getPartAAgeWiseEnrollment(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findPartAAgeWiseEnrollmentFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public List<GenderWiseEnrollmentDTO> getPartAGenderWiseEnrollment(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findPartAGenderWiseEnrollmentFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public List<IndustryWiseUANDTO> getPartAIndustryWiseUAN(String stateId,String distId,Long sectorId,  Long ageGroupId, Long genderId) {
        return dashboardRepository.findPartAIndustryWiseUanFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public List<IndustryWiseUANDTO> getPartAIndustryWiseDistribution(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findPartAIndustryWiseDistributionFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    //map
    public List<MapDTO> getStateWiseNewEmployees(Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findStateWiseNewEmployeesFiltered(sectorId,ageGroupId,genderId);
    }
    
    public List<MapDTO> getDistrictWiseNewEmployees(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findDistrictWiseNewEmployeesFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public List<MapDTO> getStateWiseEmployeeRegistrationPMBVRY(Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findStateWiseEmployeeRegistrationPMBVRYFiltered(sectorId,ageGroupId,genderId);
    }
    
    public List<MapDTO> getDistrictWiseEmployeeRegistrationPMBVRY(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findDistrictWiseEmployeeRegistrationPMBVRYFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public List<String> getDistrictWisePincode(String stateId, String distId) {
        return dashboardRepository.findDistrictWisePincode(stateId,distId);
    }
    
    public Long getTotalNewEmployees(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.getTotalNewEmployees(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public Long getTotalEcrSubmited(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.getTotalEcrSubmited(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public Long getRegStarted(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.getRegStarted(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public Long getTotalEmpUnderScheme(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.getTotalEmpUnderScheme(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
    public List<PartBSchemeDto> getPartBDistrictDetails(String stateId, String distId,Long sectorId, Long ageGroupId, Long genderId) {
        return dashboardRepository.findPartBDistrictDetailsFiltered(stateId,distId,sectorId,ageGroupId,genderId);
    }
    
}

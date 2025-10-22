package com.login.auth.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "dim_district_map")
public class DimDistrictMap {

    @Id
    @Column(name = "dist_id", nullable = false)
    private String distId;

    @Column(name = "state_id")
    private String stateId;

    @Column(name = "state_name")
    private String stateName;

    @Column(name = "dist_name")
    private String distName;

    @Column(name = "dist_label")
    private String distLabel;

    @Column(name = "district_com_name")
    private String districtComName;
    
    public DimDistrictMap() {
    }
    
    

	public DimDistrictMap(String distId, String stateId, String stateName, String distName, String distLabel,
			String districtComName) {
		super();
		this.distId = distId;
		this.stateId = stateId;
		this.stateName = stateName;
		this.distName = distName;
		this.distLabel = distLabel;
		this.districtComName = districtComName;
	}

	public String getDistId() {
		return distId;
	}

	public void setDistId(String distId) {
		this.distId = distId;
	}

	public String getStateId() {
		return stateId;
	}

	public void setStateId(String stateId) {
		this.stateId = stateId;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public String getDistName() {
		return distName;
	}

	public void setDistName(String distName) {
		this.distName = distName;
	}

	public String getDistLabel() {
		return distLabel;
	}

	public void setDistLabel(String distLabel) {
		this.distLabel = distLabel;
	}

	public String getDistrictComName() {
		return districtComName;
	}

	public void setDistrictComName(String districtComName) {
		this.districtComName = districtComName;
	}
    
    
}
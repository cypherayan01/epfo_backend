package com.login.auth.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "dim_state_map")
public class DimStateMap {

    @Id
    @Column(name = "state_id", nullable = false)
    private String stateId;

    @Column(name = "state_label")
    private String stateLabel;

    @Column(name = "state_name")
    private String stateName;

    @Column(name = "state_alias_name")
    private String stateAliasName;

    @Column(name = "map_x")
    private Integer mapX;

    @Column(name = "map_y")
    private Integer mapY;

    @Column(name = "state_com_name", length = 40)
    private String stateComName;
    
    public DimStateMap() {
		
	}
    

	public DimStateMap(String stateId, String stateLabel, String stateName, String stateAliasName, Integer mapX,
			Integer mapY, String stateComName) {
		super();
		this.stateId = stateId;
		this.stateLabel = stateLabel;
		this.stateName = stateName;
		this.stateAliasName = stateAliasName;
		this.mapX = mapX;
		this.mapY = mapY;
		this.stateComName = stateComName;
	}

	public String getStateId() {
		return stateId;
	}

	public void setStateId(String stateId) {
		this.stateId = stateId;
	}

	public String getStateLabel() {
		return stateLabel;
	}

	public void setStateLabel(String stateLabel) {
		this.stateLabel = stateLabel;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public String getStateAliasName() {
		return stateAliasName;
	}

	public void setStateAliasName(String stateAliasName) {
		this.stateAliasName = stateAliasName;
	}

	public Integer getMapX() {
		return mapX;
	}

	public void setMapX(Integer mapX) {
		this.mapX = mapX;
	}

	public Integer getMapY() {
		return mapY;
	}

	public void setMapY(Integer mapY) {
		this.mapY = mapY;
	}

	public String getStateComName() {
		return stateComName;
	}

	public void setStateComName(String stateComName) {
		this.stateComName = stateComName;
	}
    
    
    
}
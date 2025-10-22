package com.login.auth.repository;

import com.login.auth.dto.AgeWiseEnrollmentDTO;
import com.login.auth.dto.GenderWiseEnrollmentDTO;
import com.login.auth.dto.IndustryWiseUANDTO;
import com.login.auth.dto.MapDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DashboardRepository {

	 @Autowired
	  private JdbcTemplate jdbcTemplate;

	 public List<AgeWiseEnrollmentDTO> findAgeWiseEnrollmentFiltered(
	            String stateId, Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
				    SELECT "AGE_SLAB" AS ageSlab,
				           SUM("TOTAL_NEW_EMPLOYEES") AS totalEnrollments,
				           ROUND(SUM("TOTAL_NEW_EMPLOYEES") * 100.0 / (
				               SELECT SUM("TOTAL_NEW_EMPLOYEES") FROM public.pmvbry_part_b_scheme
				           ), 2) AS sharePercent
				     FROM public.pmvbry_part_b_scheme
				     WHERE "AGE_SLAB" <> ''
				""");

			List<Object> params = new ArrayList<>();

			if (stateId != null && stateId != "") {
			    sql.append(" AND state_id = ?");
			    params.add(stateId);
			}
			if (sectorId != null && sectorId != 0) {
			    sql.append(" AND sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append(" GROUP BY \"AGE_SLAB\" ORDER BY \"AGE_SLAB\"");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new AgeWiseEnrollmentDTO(
			        rs.getString("ageSlab"),
			        rs.getLong("totalEnrollments"),
			        rs.getDouble("sharePercent")
			    )
			);

	    }
	 
	 
	 public List<GenderWiseEnrollmentDTO> findGenderWiseEnrollmentFiltered(
	            String stateId, Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
				    SELECT  "GENDER_CAT" genderCategory,SUM("TOTAL_NEW_EMPLOYEES") AS totalUans,ROUND(SUM("TOTAL_NEW_EMPLOYEES") * 100.0 / (SELECT SUM("TOTAL_NEW_EMPLOYEES") FROM public.pmvbry_part_b_scheme), 4) AS percentShare
					FROM   public.pmvbry_part_b_scheme
					WHERE  "GENDER_CAT" IS NOT NULL AND TRIM("GENDER_CAT") <> ''
				""");

			List<Object> params = new ArrayList<>();

			if (stateId != null && stateId != "") {
			    sql.append(" AND state_id = ?");
			    params.add(stateId);
			}
			if (sectorId != null && sectorId != 0) {
			    sql.append(" AND sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append(" GROUP BY \"GENDER_CAT\" ORDER BY \"GENDER_CAT\"");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new GenderWiseEnrollmentDTO(
			        rs.getString("genderCategory"),
			        rs.getLong("totalUans"),
			        rs.getDouble("percentShare")
			    )
			);

	    }
	 
	 public List<IndustryWiseUANDTO> findIndustryWiseUanFiltered(
	            String stateId, Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
				   SELECT  "INDUSTRY_DESC"  as INDUSTRY_DESC, SUM("TOTAL_NEW_EMPLOYEES") AS TOTAL_UANS,  ROUND(SUM("TOTAL_NEW_EMPLOYEES") * 100.0 / (SELECT SUM("TOTAL_NEW_EMPLOYEES") FROM public.pmvbry_part_b_scheme), 2) AS PERCENT_SHARE
					FROM   public.pmvbry_part_b_scheme
					WHERE "INDUSTRY_DESC" IS NOT NULL AND TRIM("INDUSTRY_DESC") <> ''
				""");

			List<Object> params = new ArrayList<>();

			if (stateId != null && stateId != "") {
			    sql.append(" AND state_id = ?");
			    params.add(stateId);
			}
			if (sectorId != null && sectorId != 0) {
			    sql.append(" AND sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append(" GROUP BY \"INDUSTRY_DESC\" ORDER BY PERCENT_SHARE desc limit 10  ");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new IndustryWiseUANDTO(
			        rs.getString("INDUSTRY_DESC"),
			        rs.getLong("TOTAL_UANS"),
			        rs.getDouble("PERCENT_SHARE")
			    )
			);

	    }
	 
	 public List<IndustryWiseUANDTO> findIndustryWiseDistributionFiltered(
	            String stateId, Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
				   SELECT 
					    "INDUSTRY_DESC" as INDUSTRY_DESC, COUNT(*) AS total_establishments,
					    ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER (),2) AS percent_share 
						FROM public.pmvbry_part_b_scheme
					WHERE "INDUSTRY_DESC" IS NOT null
				""");

			List<Object> params = new ArrayList<>();

			if (stateId != null && stateId != "") {
			    sql.append(" AND state_id = ?");
			    params.add(stateId);
			}
			if (sectorId != null && sectorId != 0) {
			    sql.append(" AND sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append(" GROUP BY \"INDUSTRY_DESC\" ORDER BY total_establishments desc limit 10  ");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new IndustryWiseUANDTO(
			        rs.getString("INDUSTRY_DESC"),
			        rs.getLong("total_establishments"),
			        rs.getDouble("percent_share")
			    )
			);

	    }
	 
	// part a
	 
	 public List<AgeWiseEnrollmentDTO> findPartAAgeWiseEnrollmentFiltered(
	            String stateId, Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
				   SELECT "AGE_SLAB" as ageSlab, SUM("PROBABLE_SCHEME_A_MEMS") AS totalEnrollments, ROUND(SUM("PROBABLE_SCHEME_A_MEMS") * 100.0 / (SELECT SUM("PROBABLE_SCHEME_A_MEMS") FROM pmvbry_probable_scheme_part_a), 2) AS sharePercent
					FROM  public.pmvbry_probable_scheme_part_a
					where "AGE_SLAB" <> '' 
				""");

			List<Object> params = new ArrayList<>();

			if (stateId != null && stateId != "") {
			    sql.append(" AND state_id = ?");
			    params.add(stateId);
			}
			if (sectorId != null && sectorId != 0) {
			    sql.append(" AND sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append(" GROUP BY \"AGE_SLAB\" ORDER BY \"AGE_SLAB\"");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new AgeWiseEnrollmentDTO(
			        rs.getString("ageSlab"),
			        rs.getLong("totalEnrollments"),
			        rs.getDouble("sharePercent")
			    )
			);

	    }
	 
	 
	 public List<GenderWiseEnrollmentDTO> findPartAGenderWiseEnrollmentFiltered(
	            String stateId, Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
				    SELECT "GENDER_CAT" as genderCategory,SUM("PROBABLE_SCHEME_A_MEMS") AS totalUans,ROUND(SUM("PROBABLE_SCHEME_A_MEMS") * 100.0/ (SELECT SUM("PROBABLE_SCHEME_A_MEMS") FROM public.pmvbry_probable_scheme_part_a),4) AS percentShare
					FROM public.pmvbry_probable_scheme_part_a
					WHERE  "GENDER_CAT" IS NOT NULL AND TRIM("GENDER_CAT") <> ''
				""");

			List<Object> params = new ArrayList<>();

			if (stateId != null && stateId != "") {
			    sql.append(" AND state_id = ?");
			    params.add(stateId);
			}
			if (sectorId != null && sectorId != 0) {
			    sql.append(" AND sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append(" GROUP BY \"GENDER_CAT\" ORDER BY \"GENDER_CAT\"");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new GenderWiseEnrollmentDTO(
			        rs.getString("genderCategory"),
			        rs.getLong("totalUans"),
			        rs.getDouble("percentShare")
			    )
			);

	    }
	 
	 public List<IndustryWiseUANDTO> findPartAIndustryWiseUanFiltered(
	            String stateId, Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
				  SELECT "INDUSTRY" as INDUSTRY_DESC, SUM("PROBABLE_SCHEME_A_MEMS") AS TOTAL_UANS, ROUND(SUM("PROBABLE_SCHEME_A_MEMS") * 100.0 /(SELECT SUM("PROBABLE_SCHEME_A_MEMS") FROM public.pmvbry_probable_scheme_part_a), 2) AS PERCENT_SHARE
					FROM public.pmvbry_probable_scheme_part_a
					WHERE "INDUSTRY" IS NOT NULL AND TRIM("INDUSTRY") <> ''
				""");

			List<Object> params = new ArrayList<>();

			if (stateId != null && stateId != "") {
			    sql.append(" AND state_id = ?");
			    params.add(stateId);
			}
			if (sectorId != null && sectorId != 0) {
			    sql.append(" AND sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append(" GROUP BY \"INDUSTRY\" ORDER BY PERCENT_SHARE desc limit 10  ");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new IndustryWiseUANDTO(
			        rs.getString("INDUSTRY_DESC"),
			        rs.getLong("TOTAL_UANS"),
			        rs.getDouble("PERCENT_SHARE")
			    )
			);

	    }
	 
	 public List<IndustryWiseUANDTO> findPartAIndustryWiseDistributionFiltered(
	            String stateId, Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
				   SELECT "INDUSTRY" as INDUSTRY_DESC,COUNT(*) AS total_establishments, ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER (), 2) AS percent_share
					FROM  public.pmvbry_probable_scheme_part_a
					WHERE  "INDUSTRY" IS NOT null
				""");

			List<Object> params = new ArrayList<>();

			if (stateId != null && stateId != "") {
			    sql.append(" AND state_id = ?");
			    params.add(stateId);
			}
			if (sectorId != null && sectorId != 0) {
			    sql.append(" AND sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append(" GROUP BY \"INDUSTRY\" ORDER BY total_establishments desc limit 10  ");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new IndustryWiseUANDTO(
			        rs.getString("INDUSTRY_DESC"),
			        rs.getLong("total_establishments"),
			        rs.getDouble("percent_share")
			    )
			);

	    }
	 
	 
	 public List<MapDTO> findStateWiseNewEmployeesFiltered(
	            Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
				   select state_id as label,sum("TOTAL_NEW_EMPLOYEES") as value  from pmvbry_part_b_scheme ppbs where state_id is not null
				""");

			List<Object> params = new ArrayList<>();

			
			if (sectorId != null && sectorId != 0) {
			    sql.append(" and  sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append("  group by state_id ");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new MapDTO(
			        rs.getString("label"),
			        rs.getLong("value")
			    )
			);

	    }
	 
	 public List<MapDTO> findDistrictWiseNewEmployeesFiltered(
	            String stateId, Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
				   select district_id as label,sum("TOTAL_NEW_EMPLOYEES") as value  from pmvbry_part_b_scheme ppbs where district_id is not null
				""");

			List<Object> params = new ArrayList<>();

			if (stateId != null && stateId != "") {
			    sql.append(" and state_id = ?");
			    params.add(stateId);
			}
			if (sectorId != null && sectorId != 0) {
			    sql.append(" AND sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append(" group by district_id ");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new MapDTO(
			        rs.getString("label"),
			        rs.getLong("value")
			    )
			);

	    }
	 
	 
	 public List<MapDTO> findStateWiseEmployeeRegistrationPMBVRYFiltered(
	            Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""				  
		 			select state_id as label, sum("PROBABLE_SCHEME_A_MEMS") as value from public.pmvbry_probable_scheme_part_a where state_id is not null
				""");

			List<Object> params = new ArrayList<>();

			
			if (sectorId != null && sectorId != 0) {
			    sql.append(" and sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append("  group by state_id ");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new MapDTO(
			        rs.getString("label"),
			        rs.getLong("value")
			    )
			);

	    }
	 
	 public List<MapDTO> findDistrictWiseEmployeeRegistrationPMBVRYFiltered(
	            String stateId, Long sectorId, Long ageGroupId, Long genderId) {

		 StringBuilder sql = new StringBuilder("""
		 		select district_id as label, sum("PROBABLE_SCHEME_A_MEMS") as value from public.pmvbry_probable_scheme_part_a where district_id is not null
				""");

			List<Object> params = new ArrayList<>();

			if (stateId != null && stateId != "") {
			    sql.append(" and  state_id = ?");
			    params.add(stateId);
			}
			if (sectorId != null && sectorId != 0) {
			    sql.append(" AND sector_id = ?");
			    params.add(sectorId);
			}
			if (ageGroupId != null && ageGroupId != 0) {
			    sql.append(" AND age_group_id = ?");
			    params.add(ageGroupId);
			}
			if (genderId != null && genderId != 0) {
			    sql.append(" AND gender_id = ?");
			    params.add(genderId);
			}

			sql.append(" group by district_id ");

			return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) ->
			    new MapDTO(
			        rs.getString("label"),
			        rs.getLong("value")
			    )
			);

	    }
	}
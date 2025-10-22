package com.login.auth.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.login.auth.entity.DimStateMap;

public interface DimStateRepository extends JpaRepository<DimStateMap, String> {

}

package com.login.auth.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.login.auth.entity.AgeGroup;

public interface AgeGroupRepository extends JpaRepository<AgeGroup, Long> {

}

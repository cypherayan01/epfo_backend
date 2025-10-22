package com.login.auth.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.login.auth.entity.Gender;

public interface GenderRepository extends JpaRepository<Gender, Long> {

}

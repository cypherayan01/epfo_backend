package com.login.auth.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.login.auth.entity.Sector;

public interface SectorRepository extends JpaRepository<Sector, Long> {

}

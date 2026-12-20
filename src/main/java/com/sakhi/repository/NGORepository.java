package com.sakhi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sakhi.entity.NGO;

public interface NGORepository extends JpaRepository<NGO, Long> {

    Optional<NGO> findByEmail(String email);

    boolean existsByEmail(String email);

    List<NGO> findByApprovedTrue();

    List<NGO> findByApprovedFalse();
}
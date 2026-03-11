package com.luminar.placementtracker.repository;

import com.luminar.placementtracker.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    List<Company> findByUserIdOrderByCreatedAtDesc(Long userId);

    Optional<Company> findByIdAndUserId(Long id, Long userId);

    long countByUserId(Long userId);
}

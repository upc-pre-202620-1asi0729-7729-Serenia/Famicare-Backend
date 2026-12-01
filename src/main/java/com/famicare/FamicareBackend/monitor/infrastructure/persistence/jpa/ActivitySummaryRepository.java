package com.famicare.FamicareBackend.monitor.infrastructure.persistence.jpa;

import com.famicare.FamicareBackend.monitor.domain.model.aggregates.ActivitySummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ActivitySummaryRepository extends JpaRepository<ActivitySummary, Long> {
    Optional<ActivitySummary> findByElderlyProfileId(Long elderlyProfileId);
}
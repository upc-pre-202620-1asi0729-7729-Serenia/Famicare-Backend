package com.famicare.FamicareBackend.iam.infrastructure.persistence.jpa;

import com.famicare.FamicareBackend.iam.domain.model.aggregates.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailValue(String email);
    boolean existsByEmailValue(String email);
}

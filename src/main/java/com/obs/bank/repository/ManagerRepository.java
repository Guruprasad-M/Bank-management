package com.obs.bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.obs.bank.entity.Manager;
import java.util.Optional;

public interface ManagerRepository extends JpaRepository<Manager, Long> {
    Optional<Manager> findByEmail(String email);
}
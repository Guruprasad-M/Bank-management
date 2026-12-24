package com.obs.bank.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.obs.bank.entity.RegistrationRequest;

public interface RegistrationRequestRepository extends JpaRepository<RegistrationRequest, Long> {
    List<RegistrationRequest> findByStatus(String status);
}











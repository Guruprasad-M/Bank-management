package com.obs.bank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.obs.bank.entity.AccountDeletionRequest;

public interface AccountDeletionRequestRepository extends JpaRepository<AccountDeletionRequest, Long> {
	 List<AccountDeletionRequest> findByStatus(String status);
}

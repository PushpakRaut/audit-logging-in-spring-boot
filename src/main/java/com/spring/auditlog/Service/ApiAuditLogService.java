package com.spring.auditlog.Service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.spring.auditlog.Entity.ApiAuditLog;
import com.spring.auditlog.Repository.ApiAuditLogRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApiAuditLogService {

	private final ApiAuditLogRepository repository;
	
	@Async
	public void save(ApiAuditLog log) {
		repository.save(log);
	}
}

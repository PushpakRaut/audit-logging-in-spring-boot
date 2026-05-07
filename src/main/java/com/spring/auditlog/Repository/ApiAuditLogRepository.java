package com.spring.auditlog.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.spring.auditlog.Entity.ApiAuditLog;

public interface ApiAuditLogRepository extends MongoRepository<ApiAuditLog, String>{

}

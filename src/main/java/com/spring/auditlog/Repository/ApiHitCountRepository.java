package com.spring.auditlog.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.spring.auditlog.Entity.ApiHitCounter;

public interface ApiHitCountRepository extends MongoRepository<ApiHitCounter, String>{

}

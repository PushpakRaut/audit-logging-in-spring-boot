package com.spring.auditlog.Service;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.spring.auditlog.Entity.ApiHitCounter;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApiHitLogService {

	private final MongoTemplate mongoTemplate;
	
	public void incrementHit(String uri) {
		Query query = new Query(Criteria.where("_id").is(uri));
		Update update = new Update().inc("hitCount", 1);
		
		mongoTemplate.upsert(query, update, ApiHitCounter.class);
	}
}

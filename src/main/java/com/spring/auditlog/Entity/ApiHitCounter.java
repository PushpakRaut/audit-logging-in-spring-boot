package com.spring.auditlog.Entity;

import org.springframework.data.annotation.Id;

import lombok.Data;

@Data
public class ApiHitCounter {
	
	@Id
	private String uri;
	
	private long hitCount;
}

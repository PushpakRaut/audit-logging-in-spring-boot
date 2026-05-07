package com.spring.auditlog.Entity;

import java.time.Instant;

import org.springframework.data.annotation.Id;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ApiAuditLog {

    @Id
    private String id;

    private String method;
    private String uri;
    private String queryParams;

    private String requestBody;
    private String responseBody;

    private int statusCode;
    private long durationMs;

    private String clientIp;
    private Instant timestamp;
}
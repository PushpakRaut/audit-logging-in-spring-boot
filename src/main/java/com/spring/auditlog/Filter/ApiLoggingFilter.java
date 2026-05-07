package com.spring.auditlog.Filter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import com.spring.auditlog.Entity.ApiAuditLog;
import com.spring.auditlog.Service.ApiAuditLogService;
import com.spring.auditlog.Service.ApiHitLogService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ApiLoggingFilter extends OncePerRequestFilter {

	private final ApiAuditLogService auditLogService;
	private final ApiHitLogService hitLogService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request,
									HttpServletResponse response,
									FilterChain filterchain) throws IOException, ServletException {
		
		long startTime = System.currentTimeMillis();
		
		ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(request, 4096);
		ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(response);
		
		hitLogService.incrementHit(request.getRequestURI());
		
		filterchain.doFilter(wrappedRequest, wrappedResponse);
		
		long duration = System.currentTimeMillis() - startTime;
		
		String requestBody = new String(
				wrappedRequest.getContentAsByteArray(),
				StandardCharsets.UTF_8);
		
		String responseBody = new String(
				wrappedResponse.getContentAsByteArray(),
				StandardCharsets.UTF_8);
		
		ApiAuditLog log = ApiAuditLog.builder()
				.method(request.getMethod())
				.uri(request.getRequestURI())
				.queryParams(request.getQueryString())
				.requestBody(truncate(requestBody))
				.responseBody(truncate(responseBody))
				.statusCode(response.getStatus())
				.durationMs(duration)
				.clientIp(request.getRemoteAddr())
				.timestamp(Instant.now())
				.build();
		
		auditLogService.save(log);
		
		wrappedResponse.copyBodyToResponse();
	}
	
	private String truncate(String data) {
		if(data == null) return null;
		return data.length() > 5000
				? data.substring(0, 5000) + "...TRUNCATED"
				: data;
	}
	
	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) {
		String path = request.getRequestURI();
		return path.startsWith("/actuator") || path.startsWith("/health");
	}
}

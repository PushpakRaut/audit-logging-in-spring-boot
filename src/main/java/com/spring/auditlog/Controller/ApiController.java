package com.spring.auditlog.Controller;

import java.time.Instant;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

	
	@PostMapping("/hello")
	public Map<String, Object> hello (@RequestBody Map<String, Object> body) {
		return Map.of(
					"message", "Hello API",
					"received", body,
					"time", Instant.now()
				);
	}
	
	@GetMapping("/status")
	public String Status() {
		return "Ok";
	}
}

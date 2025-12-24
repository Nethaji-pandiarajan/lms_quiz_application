package com.learningTool.quiz.util;

import java.util.UUID;

import org.springframework.stereotype.Component;

@Component
public class ServiceUtil {
	
	public String generateUUID(String base) {
		return base + UUID.randomUUID().toString().replace("-", "").substring(0, 6).toUpperCase();
	}  

	public boolean isEmpty(String v) {
		return v == null || v.trim().isEmpty() || v.isBlank();
	}

}

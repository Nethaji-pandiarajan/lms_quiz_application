package com.learningTool.quiz.util;

import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class AuditLogsUtil {
	
	private static final Logger logger = LoggerFactory.getLogger(AuditLogsUtil.class);
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Autowired
	private SQLPropertiesUtil sqlPropertiesUtil;
	
	/** Helper to load SQL from properties */
	private String query(String key) {
		return sqlPropertiesUtil.get(key);
	}
	
	
	public void safeLogAudit(String userId, String roleId, String actionType,String activityName) throws SQLException {

		try {
			jdbcTemplate.update(query("sql.audit.insert"), userId, roleId, activityName, actionType);
		} catch (Exception e) {
			logger.error("Failed to insert audit log for action {}", actionType, e);
		}
	}

}

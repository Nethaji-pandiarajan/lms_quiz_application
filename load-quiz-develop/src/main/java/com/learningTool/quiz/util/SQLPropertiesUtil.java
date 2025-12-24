package com.learningTool.quiz.util;

import java.io.IOException;
import java.util.Properties;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
public class SQLPropertiesUtil {

    private final Properties sqlQueries = new Properties();

    public SQLPropertiesUtil() {
        try {
            sqlQueries.load(new ClassPathResource("application.sql.properties").getInputStream());
        } catch (IOException e) {
            throw new RuntimeException("Unable to load SQL Properties!", e);
        }
    }

    public String get(String key) {
        return sqlQueries.getProperty(key);
    }
    
    
}

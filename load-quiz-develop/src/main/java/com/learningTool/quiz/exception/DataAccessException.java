package com.learningTool.quiz.exception;

public class DataAccessException extends RuntimeException {
	
	private static final long serialVersionUID = -2157232178786097032L;

	public DataAccessException(String message, Throwable cause) {
		super(message, cause);
	}
}

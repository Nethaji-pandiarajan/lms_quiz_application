package com.learningTool.quiz.exception;

public class NotFoundException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 5064046478776940484L;

	public NotFoundException(String message) {
		super(message);
	}
}
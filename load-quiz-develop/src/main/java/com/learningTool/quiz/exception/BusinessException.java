package com.learningTool.quiz.exception;

public class BusinessException extends RuntimeException {

	private static final long serialVersionUID = -6352515056824551530L;

	public BusinessException(String message) {
        super(message);
    }
}

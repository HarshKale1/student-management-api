package com.intern.student.exceptionhandler;

import org.springframework.http.HttpStatus;

public class BadRequestTypeException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String message;
	private HttpStatus status;
	public BadRequestTypeException(String m,HttpStatus s) {
		this.message=m;
		this.status=s;
	}
	public String getMessage() {
		return message;
	}
	public HttpStatus getStatus() {
		return status;
	}
}

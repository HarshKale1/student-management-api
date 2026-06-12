package com.intern.student.exceptionhandler;

import org.springframework.http.HttpStatus;

public class NullPointerException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String message;
	private HttpStatus status;
	public NullPointerException(String m,HttpStatus s) {
		this.message=m;
		this.status=s;
	}
	public String getId() {
		return message;
	}
	public HttpStatus getStatus() {
		return status;
	}
}

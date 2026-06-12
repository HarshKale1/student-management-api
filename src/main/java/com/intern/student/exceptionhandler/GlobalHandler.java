package com.intern.student.exceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandler {
	@ExceptionHandler
	public ResponseEntity<ErrorResponse> NullPointer(NullPointerException ex) {
		ErrorResponse er=new ErrorResponse(ex.getMessage(),ex.getStatus());
		return new ResponseEntity<>(er,HttpStatus.NOT_ACCEPTABLE);
	}
	@ExceptionHandler
	public ResponseEntity<ErrorResponse> BadRequestType(BadRequestTypeException ex){
		ErrorResponse er=new ErrorResponse(ex.getMessage(),ex.getStatus());
		return new ResponseEntity<>(er,HttpStatus.BAD_REQUEST);
	}
}

package com.example.demo.globalExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.exception.EmployeeServiceException;

@ControllerAdvice
public class globalExceptionHandler {

	@ExceptionHandler
	public ResponseEntity handleEmployeeException(EmployeeServiceException e)
	{
		return new ResponseEntity<>(e.getMessage(),e.getHttpstatus());
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity handleException(EmployeeServiceException e)
	{
		return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
	}
}

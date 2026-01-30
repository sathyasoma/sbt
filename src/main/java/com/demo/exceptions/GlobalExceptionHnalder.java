package com.demo.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice //this class will acts as global exception for all controller classe
public class GlobalExceptionHnalder {

	@ExceptionHandler(ResourseNotFoundException.class) //handle indivudually
	public ResponseEntity<String> handleMethodNotFound(ResourseNotFoundException ex)
	{
		return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
	}
	
	//TO HANDLE VALIDATION ERRORS
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> handleMethodValidation
	(MethodArgumentNotValidException ex)
	{
		Map<String,String> errors= new HashMap();
		ex.getBindingResult().getFieldErrors().forEach(
			e->errors.put(e.getField(), e.getDefaultMessage())
				);
		return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
	}
}

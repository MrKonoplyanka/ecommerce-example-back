package com.example.demo.core.infrastructures.exceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.usuario.domain.exceptions.InvalidPasswordException;

@ControllerAdvice
public class GlobalExceptionHandler {

	 @ExceptionHandler(InvalidPasswordException.class)
	    public ResponseEntity<String> handleInvalidPasswordException(InvalidPasswordException ex) {
	        return ResponseEntity
	                .status(HttpStatus.UNAUTHORIZED)
	                .body(ex.getMessage());
	    }
}

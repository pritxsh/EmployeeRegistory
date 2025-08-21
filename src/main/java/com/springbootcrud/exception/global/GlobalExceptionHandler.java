package com.springbootcrud.exception.global;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.springbootcrud.custom.exception.BusinessException;
import com.springbootcrud.custom.exception.ControllerException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ControllerException> handleBusinessException(BusinessException be){
		
		ControllerException con = new ControllerException(be.getErrorCode(), be.getErrorMessage());
		
		return new ResponseEntity<>(con,HttpStatus.BAD_REQUEST);
	}
	
	  @ExceptionHandler(Exception.class)
	    public ResponseEntity<ControllerException> handleGenericException(Exception e) {
	        ControllerException con = new ControllerException("ILM_500", "Internal server error: " + e.getMessage());
	        return new ResponseEntity<>(con, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
	


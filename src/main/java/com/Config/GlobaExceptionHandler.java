package com.Config;

import java.util.HashMap;
import java.util.Map;

import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobaExceptionHandler {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String, Object> handler(MethodArgumentNotValidException e) {
		Map<String, Object> errors = new HashMap<>();
		for(FieldError o:e.getBindingResult().getFieldErrors()) {
			errors.put(o.getField(), o.getDefaultMessage());
			
		}
		return errors;
	}
}

package com.example.webapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ProductNotFoundException extends RuntimeException {
	public ProductNotFoundException(String message) {
		super(message);
	}

}

@ResponseStatus(HttpStatus.BAD_REQUEST)
class BadRequestException extends RuntimeException{
	public BadRequestException(String message) {
		super(message);
	}
}

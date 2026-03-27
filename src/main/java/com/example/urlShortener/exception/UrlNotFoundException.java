package com.example.urlShortener.exception;

public class UrlNotFoundException extends RuntimeException {
	public UrlNotFoundException(String message) {
		super(message);
	}
}

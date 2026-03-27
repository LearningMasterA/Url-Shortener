package com.example.urlShortener.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.urlShortener.service.UrlService;

@RestController
public class UrlController {
	@Autowired
	private UrlService service;
	
	@PostMapping("/api/shorten")
	public String shorten(@RequestBody String url) {
		String code=service.shortenUrl(url);
		return "http://localhost:8080/"+code;
	}
	
	@GetMapping("/{shortCode}")
	public ResponseEntity<?> redirect(@PathVariable String shortCode){
		System.out.println("Received code: " + shortCode);
		String originalUrl=service.getOriginalUrl(shortCode);
		return ResponseEntity.status(HttpStatus.FOUND)
				.location(URI.create(originalUrl))
				.build();
	}
	

}

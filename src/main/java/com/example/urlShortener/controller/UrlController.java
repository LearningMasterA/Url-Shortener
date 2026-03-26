package com.example.urlShortener.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.urlShortener.service.UrlService;

@RestController
@RequestMapping("/api")
public class UrlController {
	@Autowired
	private UrlService service;
	
	@PostMapping("/shorten")
	public String shorten(@RequestBody String url) {
		String code=service.shortenUrl(url);
		return "http://localhost:8080/"+code;
	}
	

}

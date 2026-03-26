package com.example.urlShortener.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.urlShortener.model.UrlMapping;
import com.example.urlShortener.repository.UrlRepository;
import com.example.urlShortener.util.Base62Encoder;

import io.netty.util.Mapping;

@Service
public class UrlService {
	
	@Autowired
	private UrlRepository repo;
	
	public String shortenUrl(String originalUrl) {
	  UrlMapping mapping=new UrlMapping();
	  mapping.setOriginalUrl(originalUrl);
	  mapping.setCreatedAt(LocalDateTime.now());
	  mapping=repo.save(mapping);
	  
	  String shortCode=Base62Encoder.encode(mapping.getId());
	  mapping.setShortCode(shortCode);
	  repo.save(mapping);
	  return shortCode;
	
	}

}

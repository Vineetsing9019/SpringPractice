// Learning REST controllers in a Spring Boot e-commerce project - practice class from ShopKart, pushed 2026-12-03
package com.itvedant.shopkart.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itvedant.shopkart.services.ProductService;

@RestController
public class ProductController {
	@Autowired
	private ProductService service;
	
	@GetMapping("/categories")
	public ResponseEntity<?> getCategories(){
		return new ResponseEntity<>(service.getAllCategories(),HttpStatus.OK);
	}
}


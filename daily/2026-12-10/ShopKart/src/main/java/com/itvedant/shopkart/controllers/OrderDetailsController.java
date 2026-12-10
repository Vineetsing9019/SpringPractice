// Learning REST controllers in a Spring Boot e-commerce project - practice class from ShopKart, pushed 2026-12-08
package com.itvedant.shopkart.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.itvedant.shopkart.services.OrderDetailService;

@RestController
public class OrderDetailsController {
	
	@Autowired
	private OrderDetailService service;
	
	@GetMapping("/orderDetails/{orderId}")
	public ResponseEntity<?> getOrderDetails(@PathVariable String orderId){
		return new ResponseEntity<>(service.getAllOrderDetails(orderId),HttpStatus.OK);
	}
}


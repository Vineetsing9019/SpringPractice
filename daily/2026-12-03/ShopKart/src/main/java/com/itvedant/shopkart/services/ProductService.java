// Learning the service layer in a Spring Boot e-commerce project - practice class from ShopKart, pushed 2026-12-03
package com.itvedant.shopkart.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itvedant.shopkart.repositories.ProductRepository;

@Service
public class ProductService {
	@Autowired
	private ProductRepository repository;
	
	public List<String> getAllCategories(){
		return repository.findDistinctCategories();
	}
}


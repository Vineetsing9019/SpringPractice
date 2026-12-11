// Learning entity models in a Spring Boot e-commerce project - practice class from ShopKart, pushed 2026-12-08
package com.itvedant.shopkart.models;

import java.time.LocalDateTime;

import org.springframework.data.rest.core.config.Projection;

@Projection(types = {Orders.class})
public interface OrderProjection {
	
	public String getOrderId();
	public String getPaymentId();
	public LocalDateTime getOrderDate() ;
	public int getTotalBill();
	
}


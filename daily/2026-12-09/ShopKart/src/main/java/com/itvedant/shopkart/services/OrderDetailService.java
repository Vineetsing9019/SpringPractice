// Learning the service layer in a Spring Boot e-commerce project - practice class from ShopKart, pushed 2026-12-09
package com.itvedant.shopkart.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itvedant.shopkart.models.OrderDetail;
import com.itvedant.shopkart.models.Orders;
import com.itvedant.shopkart.repositories.OrderDetailRepository;
import com.itvedant.shopkart.repositories.OrdersRepository;

@Service
public class OrderDetailService {
	@Autowired
	private OrderDetailRepository orderDetailRepository;
	
	@Autowired
	private OrdersRepository ordersRepository;
	
	public List<OrderDetail> getAllOrderDetails(String orderId){
		Orders o = ordersRepository.findById(orderId).get();
		
		List<OrderDetail> details = orderDetailRepository.findAllByOrders(o);
		return details;
	}
}


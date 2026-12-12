// Learning repositories in a Spring Boot e-commerce project - practice class from ShopKart, pushed 2026-12-08
package com.itvedant.shopkart.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.itvedant.shopkart.models.OrderDetail;
import com.itvedant.shopkart.models.Orders;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer>{	
	List<OrderDetail> findAllByOrders(Orders orders);
}


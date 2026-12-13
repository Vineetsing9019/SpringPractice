// Learning repositories in a Spring Boot e-commerce project - practice class from ShopKart, pushed 2026-12-09
package com.itvedant.shopkart.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.itvedant.shopkart.models.OrderProjection;
import com.itvedant.shopkart.models.Orders;

@RepositoryRestResource(excerptProjection = OrderProjection.class)
public interface OrdersRepository extends JpaRepository<Orders, String>{

}


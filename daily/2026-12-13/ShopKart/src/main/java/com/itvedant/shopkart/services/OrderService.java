// Learning the service layer in a Spring Boot e-commerce project - practice class from ShopKart, pushed 2026-12-09
package com.itvedant.shopkart.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.itvedant.shopkart.models.Cart;
import com.itvedant.shopkart.models.OrderDetail;
import com.itvedant.shopkart.models.Orders;
import com.itvedant.shopkart.models.User;
import com.itvedant.shopkart.repositories.CartRepository;
import com.itvedant.shopkart.repositories.OrderDetailRepository;
import com.itvedant.shopkart.repositories.OrdersRepository;
import com.itvedant.shopkart.repositories.UserRepository;

@Service
public class OrderService {
	@Autowired
	private OrdersRepository ordersRepository;
	@Autowired
	private OrderDetailRepository orderDetailRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private CartRepository cartRepository;
	
	
	public void placeOrder(Orders orders) {
		int userId = orders.getUser().getId();
		
		User user = userRepository.findById(userId)
				.orElseThrow(()-> new ResponseStatusException(HttpStatus.BAD_REQUEST, "UserId is invalid"));
		List<Cart> cartList = user.getMyCart();
		
		int totalBill = cartList
					.stream()
					.mapToInt(Cart::getTotalPrice)
					.sum();
		
		orders.setTotalBill(totalBill);
		
		ordersRepository.save(orders);  
		
		List<OrderDetail> userOrderDetails = cartList
								.stream()
								.map(cart -> {
									OrderDetail o = new OrderDetail();
									o.setOrders(orders)	;								
									o.setProduct(cart.getProduct());									
									o.setQuantity(cart.getQuantity());								
									return o;
								})
								.toList();
		
		orderDetailRepository.saveAll(userOrderDetails);
				
		cartRepository.deleteAll(cartList);
	}
}



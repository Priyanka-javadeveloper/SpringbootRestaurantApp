package com.order.RestaurantApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.order.RestaurantApp.entity.MenuEntity;
import com.order.RestaurantApp.entity.OrderEntity;
import com.order.RestaurantApp.repository.MenuRepository;
import com.order.RestaurantApp.repository.OrderRepository;

@Service
public class OrderService {
	 @Autowired
	  public OrderRepository repository;
	  
	  
	  public OrderEntity createOrder(OrderEntity m) {
			return repository.save(m);
		}

		public OrderEntity getOrderById(Long id) {
			return repository.findById(id).orElse(null);
		}

		public OrderEntity updateOrderId(Long id, OrderEntity orderDetails) {
			OrderEntity order = getOrderById(id);

			if (order != null) {
				order.setCustomerName(orderDetails.getCustomerName());
				order.setRestaurantName(orderDetails.getRestaurantName());
				order.setTotalAmount(orderDetails.getTotalAmount());
				
				return repository.save(order);
			}
			return null;
		}

		public void deleteOrderById(Long id) {
			repository.deleteById(id);
		}

		public List<OrderEntity> getAllOrders() {
			return repository.findAll();
		}

		
}

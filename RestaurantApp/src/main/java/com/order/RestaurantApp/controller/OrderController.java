package com.order.RestaurantApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.order.RestaurantApp.entity.OrderEntity;
import com.order.RestaurantApp.repository.OrderRepository;
import com.order.RestaurantApp.service.OrderService;

import jakarta.persistence.criteria.Order;


@RestController
public class OrderController {
  
  @Autowired
	public OrderService service;

	@PostMapping("/orderentity")
	public OrderEntity saveOrder(@RequestBody OrderEntity order) {
		return service.createOrder(order);
	}
  

    @GetMapping("/orderentity")
	public List<OrderEntity> getAllOrders() { 
		return service.getAllOrders(); 
		}

	@GetMapping("/orderentity/{id}") 
	public OrderEntity getStudentById(@PathVariable("id") Long id) { 
	return service.getOrderById(id); 
	} 
	
	@PutMapping("/orderentity/{id}") 
	public OrderEntity updateStudent(@PathVariable("id") Long id, @RequestBody OrderEntity order) { 
	return service.updateOrderId(id, order); 
	} 
	
	@DeleteMapping("/orderentity/{id}") 
	public void deleteOrderById(@PathVariable("id") Long id) { 
	return ;
	} 
	
	}


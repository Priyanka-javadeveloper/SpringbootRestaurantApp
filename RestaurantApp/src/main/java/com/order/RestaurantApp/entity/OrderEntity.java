package com.order.RestaurantApp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class OrderEntity {
  private Long id;
  private String customerName;
  private String restaurantName;
  private double TotalAmount;
  
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
  
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getCustomerName() {
	return customerName;
}
public void setCustomerName(String customerName) {
	this.customerName = customerName;
}
public String getRestaurantName() {
	return restaurantName;
}
public void setRestaurantName(String restaurantName) {
	this.restaurantName = restaurantName;
}
public double getTotalAmount() {
	return TotalAmount;
}
public void setTotalAmount(double totalAmount) {
	TotalAmount = totalAmount;
}
  
  
}

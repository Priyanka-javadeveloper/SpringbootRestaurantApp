package com.order.RestaurantApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.order.RestaurantApp.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long>{

}

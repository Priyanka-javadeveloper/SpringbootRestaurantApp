package com.order.RestaurantApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.order.RestaurantApp.entity.MenuEntity;
import com.order.RestaurantApp.entity.OrderEntity;
import com.order.RestaurantApp.service.MenuService;
import com.order.RestaurantApp.service.OrderService;

public class MenuController {
	
	@Autowired
	public MenuService service;

	@PostMapping("/menuentity")
	public MenuEntity saveOrder(@RequestBody MenuEntity menu) {
		return service.createMenu(menu);
	}
  

    @GetMapping("/menuentity")
	public List<MenuEntity> getAllMenus() { 
		return service.getAllMenu(); 
		}

	@GetMapping("/menuentity/{id}") 
	public MenuEntity getMenuById(@PathVariable("id") Long id) { 
	return service.getMenuById(id); 
	} 
	
	@PutMapping("/menuentity/{id}") 
	public MenuEntity updateMenu(@PathVariable("id") Long id, @RequestBody MenuEntity menu) { 
	return service.updateMenuById(id,menu); 
	} 
	
	@DeleteMapping("/menuentity/{id}") 
	public void deleteMenuById(@PathVariable("id") Long id) { 
	return ;
	} 
}

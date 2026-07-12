package com.order.RestaurantApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.order.RestaurantApp.entity.MenuEntity;
import com.order.RestaurantApp.repository.MenuRepository;


@Service
public class MenuService {
  @Autowired
  public MenuRepository repository;
  
  
  public MenuEntity createMenu(MenuEntity m) {
		return repository.save(m);
	}

	public MenuEntity getMenuById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public MenuEntity updateMenuById(Long id, MenuEntity menuDetails) {
		MenuEntity menu = getMenuById(id);

		if (menu != null) {
			menu.setName(menuDetails.getName());
			menu.setPrice(menuDetails.getPrice());
			return repository.save(menu);
		}
		return null;
	}

	public void deleteMenuById(Long id) {
		repository.deleteById(id);
	}

	public List<MenuEntity> getAllMenu() {
		return repository.findAll();
	}

}

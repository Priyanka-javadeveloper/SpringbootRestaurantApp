package com.order.RestaurantApp.repository;

import org.hibernate.boot.jaxb.mapping.spi.JaxbPersistentAttribute;
import org.springframework.data.jpa.repository.JpaRepository;

import com.order.RestaurantApp.entity.MenuEntity;

public interface MenuRepository extends JpaRepository<MenuEntity, Long>{

}

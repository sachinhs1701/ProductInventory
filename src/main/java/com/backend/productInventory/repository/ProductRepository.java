package com.backend.productInventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.productInventory.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}

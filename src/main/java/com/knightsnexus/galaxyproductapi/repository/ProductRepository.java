package com.knightsnexus.galaxyproductapi.repository;

import com.knightsnexus.galaxyproductapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}

// extends JpaReposity<Product, Long> : provides various methods like
// save() findAll() findById() delete() udpate() pagination() sorting()
// save() findAll() findById() delete() update() pagination() sorting()
// @Repository is not mandatory here : cause JpaReposity is already internally managed by Spring
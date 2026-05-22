package com.knightsnexus.galaxyproductapi.repository;

import com.knightsnexus.galaxyproductapi.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}

package com.knightsnexus.galaxyproductapi.repository;

import com.knightsnexus.galaxyproductapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    
}

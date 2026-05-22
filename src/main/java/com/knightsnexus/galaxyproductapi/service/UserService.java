package com.knightsnexus.galaxyproductapi.service;

import com.knightsnexus.galaxyproductapi.model.User;
import com.knightsnexus.galaxyproductapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(User user) {

        user.getOrders().forEach(order -> {
            order.setUser(user);
        });
        return userRepository.save(user);
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }
}

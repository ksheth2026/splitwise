package com.example.splitWise.service;

import com.example.splitWise.model.User;
import org.springframework.stereotype.Service;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
public interface UserService {
    public void addUser(User user);
    public User getUserById(String id);
}

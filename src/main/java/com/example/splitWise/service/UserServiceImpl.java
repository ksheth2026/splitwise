package com.example.splitWise.service;

import com.example.splitWise.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
@Service
public class UserServiceImpl implements UserService {
    Map<String, User> idVsUser = new HashMap<>();
    @Override
    public void addUser(User user) {
        idVsUser.put(user.getId(), user);
    }

    @Override
    public User getUserById(String id) {
        return idVsUser.get(id);
    }
}

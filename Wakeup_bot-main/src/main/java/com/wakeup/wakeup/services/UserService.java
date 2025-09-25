package com.wakeup.wakeup.services;

import java.util.List;

import com.wakeup.wakeup.entitites.User;

public interface UserService {

    User save(User user);

    List<User> findAll();

    User findById(String id);

    void delete(User user);

    User findByPhoneNumber(String phoneNumber);
}

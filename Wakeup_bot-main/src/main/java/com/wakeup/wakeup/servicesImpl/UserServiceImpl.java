package com.wakeup.wakeup.servicesImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wakeup.wakeup.entitites.User;
import com.wakeup.wakeup.repositories.UserRepo;
import com.wakeup.wakeup.services.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public User save(User user) {

        if (user.getId() == null || user.getId().isEmpty()) {
            user.setId(UUID.randomUUID().toString());
        }
        return userRepo.save(user);

    }

    @Override
    public List<User> findAll() {

        return userRepo.findAll();

    }

    @Override
    public void delete(User user) {

        userRepo.delete(user);

    }

    @Override
    public User findById(String id) {

        return userRepo.findById(id).orElse(null);
    }

    @Override
    public User findByPhoneNumber(String phoneNumber) {

        return userRepo.findByPhoneNumber(phoneNumber);
    }

}

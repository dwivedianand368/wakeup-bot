package com.wakeup.wakeup.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wakeup.wakeup.entitites.User;

@Repository
public interface UserRepo extends JpaRepository<User, String> {

    User findByPhoneNumber(String phoneNumber);

}

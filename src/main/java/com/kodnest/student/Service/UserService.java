package com.kodnest.student.Service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.kodnest.student.DTO.*;
import com.kodnest.student.Entity.User1;

@Service
public interface UserService {

    User1 createUser(UserDTO dto);

    List<User1> getAllUsers();

    User1 getUserById(Long id);

    void deleteUser(Long id);
}
package com.kodnest.student.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kodnest.student.DTO.UserDTO;
import com.kodnest.student.Entity.User1;
import com.kodnest.student.Exception.ResourceNotFoundException;
import com.kodnest.student.Repository.UserRepository;

@Service
public class UserServiceImpl
implements UserService{

    @Autowired
    UserRepository repo;

    @Override
    public User1 createUser(UserDTO dto) {

        if(repo.existsByEmail(dto.getEmail())) {
            throw new RuntimeException(
                    "Email already exists");
        }

        User1 user = new User1();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setDepartment(dto.getDepartment());

        return repo.save(user);
    }

    @Override
    public List<User1> getAllUsers() {
        return repo.findAll();
    }

    @Override
    public User1 getUserById(Long id) {

        return repo.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "User not found"));
    }

    @Override
    public void deleteUser(Long id) {

        repo.deleteById(id);
    }
}
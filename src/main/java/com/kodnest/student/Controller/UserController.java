package com.kodnest.student.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.kodnest.student.DTO.UserDTO;
import com.kodnest.student.Entity.User1;
import com.kodnest.student.Service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService service;

    @PostMapping
    public User1 create(
            @Valid
            @RequestBody UserDTO dto){

        return service.createUser(dto);
    }

    @GetMapping
    public List<User1> getAll(){

        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public User1 getById(
            @PathVariable Long id){

        return service.getUserById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id){

        service.deleteUser(id);

        return "Deleted Successfully";
    }
}
package com.kodnest.student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodnest.student.Entity.User1;


public interface UserRepository extends JpaRepository<User1, Long>{

    boolean existsByEmail(String email);
}
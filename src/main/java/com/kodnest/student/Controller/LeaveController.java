package com.kodnest.student.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.kodnest.student.DTO.LeaveRequestDTO;
import com.kodnest.student.Entity.LeaveRequest;
import com.kodnest.student.Service.LeaveService;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    LeaveService service;

    @PostMapping("/create/{userId}")
    public LeaveRequest createLeave(
            @PathVariable Long userId,
            @RequestBody LeaveRequestDTO dto){

        return service.createLeave(
                userId,dto);
    }

    @GetMapping
    public List<LeaveRequest> getAll(){

        return service.getAllLeaves();
    }

    @PutMapping("/approve/{id}")
    public LeaveRequest approve(
            @PathVariable Long id){

        return service.approveLeave(id);
    }

    @PutMapping("/reject/{id}")
    public LeaveRequest reject(
            @PathVariable Long id){

        return service.rejectLeave(id);
    }
}

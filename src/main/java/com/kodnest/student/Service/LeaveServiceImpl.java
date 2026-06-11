package com.kodnest.student.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kodnest.student.DTO.LeaveRequestDTO;
import com.kodnest.student.Entity.LeaveRequest;
import com.kodnest.student.Entity.User1;
import com.kodnest.student.Exception.ResourceNotFoundException;
import com.kodnest.student.Repository.LeaveRepository;
import com.kodnest.student.Repository.UserRepository;
import com.kodnest.student.enums.LeaveStatus;

@Service
public class LeaveServiceImpl implements LeaveService {

    @Autowired
    private LeaveRepository leaveRepo;

    @Autowired
    private UserRepository userRepo;

    @Override
    public LeaveRequest createLeave(Long userId, LeaveRequestDTO dto) {

        User1 user = userRepo.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        // Date Validation
        if (dto.getFromDate().isAfter(dto.getToDate())) {
            throw new RuntimeException("Invalid Date Range");
        }

        LeaveRequest leave = new LeaveRequest();

        leave.setReason(dto.getReason());
        leave.setFromDate(dto.getFromDate());
        leave.setToDate(dto.getToDate());
        leave.setStatus(LeaveStatus.PENDING);
        leave.setUser(user);

        return leaveRepo.save(leave);
    }

    @Override
    public List<LeaveRequest> getAllLeaves() {
        return leaveRepo.findAll();
    }

    @Override
    public LeaveRequest approveLeave(Long id) {

        LeaveRequest leave = leaveRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Leave not found"));

        leave.setStatus(LeaveStatus.APPROVED);

        return leaveRepo.save(leave);
    }

    @Override
    public LeaveRequest rejectLeave(Long id) {

        LeaveRequest leave = leaveRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Leave not found"));

        leave.setStatus(LeaveStatus.REJECTED);

        return leaveRepo.save(leave);
    }
}
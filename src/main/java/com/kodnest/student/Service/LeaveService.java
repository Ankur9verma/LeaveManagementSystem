package com.kodnest.student.Service;

import java.util.List;

import com.kodnest.student.DTO.LeaveRequestDTO;
import com.kodnest.student.Entity.LeaveRequest;

public interface LeaveService {

    LeaveRequest createLeave(
            Long userId,
            LeaveRequestDTO dto);

    List<LeaveRequest> getAllLeaves();

    LeaveRequest approveLeave(Long id);

    LeaveRequest rejectLeave(Long id);

}

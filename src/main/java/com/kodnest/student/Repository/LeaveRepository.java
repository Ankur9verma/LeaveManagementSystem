package com.kodnest.student.Repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.kodnest.student.Entity.LeaveRequest;

public interface LeaveRepository
extends JpaRepository<LeaveRequest, Long>{

}

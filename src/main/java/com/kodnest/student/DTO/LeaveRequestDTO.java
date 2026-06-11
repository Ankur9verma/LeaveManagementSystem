package com.kodnest.student.DTO;


import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LeaveRequestDTO {

    @NotBlank
    private String reason;

    private LocalDate fromDate;

    private LocalDate toDate;

	public String getReason() {
		return reason;
	}

	public String setReason(String reason) {
		this.reason = reason;
		return reason;
	}

	public LocalDate getFromDate() {
		return fromDate;
	}

	public void setFromDate(LocalDate fromDate) {
		this.fromDate = fromDate;
	}

	public LocalDate getToDate() {
		return toDate;
	}

	public void setToDate(LocalDate toDate) {
		this.toDate = toDate;
	}
	
    
    
}
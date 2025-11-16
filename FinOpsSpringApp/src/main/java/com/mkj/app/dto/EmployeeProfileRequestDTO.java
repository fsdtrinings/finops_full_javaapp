package com.mkj.app.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeProfileRequestDTO {

	private int empCode;
	private String empName;
	private String designation;
	private String email;
	private String personalEmail;
	private long phoneNumber;
	private String fullAddress;
	private LocalDate dob;
	private LocalDate doj;
}

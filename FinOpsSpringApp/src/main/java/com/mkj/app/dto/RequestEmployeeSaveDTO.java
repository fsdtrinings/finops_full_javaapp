package com.mkj.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestEmployeeSaveDTO {

	private String name;
	private String password;
	private String designation;
	private String techName;
	private int salary;
	private String role;
}

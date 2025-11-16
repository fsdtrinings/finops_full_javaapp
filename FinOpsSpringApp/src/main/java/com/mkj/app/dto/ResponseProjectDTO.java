package com.mkj.app.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseProjectDTO {

	private int pcode;
	private String pname;
	
	private List<ResponseEmployeeDTO> allEmpDTO;
	
}

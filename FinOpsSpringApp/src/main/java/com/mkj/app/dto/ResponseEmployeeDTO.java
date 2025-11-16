package com.mkj.app.dto;

import org.springframework.hateoas.RepresentationModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseEmployeeDTO extends RepresentationModel<ResponseEmployeeDTO>
{

	private int id;
	private String name;
	private String designation;

}

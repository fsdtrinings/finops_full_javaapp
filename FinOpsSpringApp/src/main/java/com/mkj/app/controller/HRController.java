package com.mkj.app.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mkj.app.dto.RequestEmployeeSaveDTO;
import com.mkj.app.dto.ResponseDTO;
import com.mkj.app.dto.ResponseEmployeeDTO;
import com.mkj.app.entity.Employee;
import com.mkj.app.entity.KYCDocuments;
import com.mkj.app.repository.hrrepo.HREmployeeRepository;
import com.mkj.app.service.hrservice.HrEmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@RestController
@RequestMapping("/hr")
@Tag(name = "Employee Entity", description = "Operations related to Employee")
public class HRController {

	@Autowired
	HrEmployeeService hrService;
	
	private static final Logger log = LoggerFactory.getLogger(HRController.class);
	
	public HRController() {
		System.out.println("Employee Controller constructor");
	}

	@PostMapping("/employee")
	public ResponseEntity<ResponseDTO> insertEmployee(@RequestBody RequestEmployeeSaveDTO dto) {

		Employee e1 = new Employee();
		e1.setEmpName(dto.getName());
		e1.setRole(dto.getRole());
		e1.setSalary(dto.getSalary());
		e1.setDesignation(dto.getDesignation());
		e1.setPassword(dto.getPassword());
		e1.setTechName(dto.getTechName());
		
		String str = hrService.saveEmployee(e1);

		ResponseDTO dto2 = new ResponseDTO();
		dto2.setMsg(str);
		log.info("Employee created "+dto2);
		return new ResponseEntity<ResponseDTO>(dto2,HttpStatus.OK);
	}

	public ResponseEntity<String> deleteEmployeeRecord(@PathVariable int code) {
		// calling service delete operation

		// after deleting employee
		hrService.clearCache();
		return null;
	}

	@Operation(

			summary = "Operation is used to get Employee by empCode", description = "fetches the unique employee", responses = {
					@ApiResponse(responseCode = "200", description = "Employee Found"),
					@ApiResponse(responseCode = "500", description = "Exception at backend"),

			})

	@GetMapping("/employee/{code}")
	public ResponseEntity<ResponseEmployeeDTO> getEmployeebyId
	(
			@Parameter(description = "Provoide unique employee code", example = "1") @PathVariable int code) 
		throws IllegalArgumentException,NullPointerException
	{
		Employee savedEmployee = hrService.getEmployee(code);

		ResponseEmployeeDTO dto = convertToDTO(savedEmployee);
		log.info("Employee loaded "+savedEmployee.toString());		
		return new ResponseEntity<ResponseEmployeeDTO>(dto, HttpStatus.OK);
	}
	
	
	public ResponseEmployeeDTO convertToDTO(Employee e)
	{
		ResponseEmployeeDTO dto = new ResponseEmployeeDTO();
		dto.setId(e.getEmpCode());
		dto.setName(e.getEmpName());
		dto.setDesignation(e.getDesignation());
		
		return dto;
	}

	@PostMapping("/employee/{empcode}/kycdocs")
	public ResponseEntity<String> uploadKYCDoc(@RequestBody KYCDocuments docs,@PathVariable int empcode) {
		if (docs != null && empcode>1099) // as all employee code starts from 1100 onwards
		{
			String msg = hrService.uploadDocs(docs,empcode);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		}
		return new ResponseEntity<String>("Error! at backend", HttpStatus.BAD_REQUEST);
	}

	// ...../employee/1/doc?an=741852

	@PutMapping("/employee/{code}/doc")
	public ResponseEntity<Employee> linkDocsWithEmployee(@PathVariable int code,
			@RequestParam(required = true) int an) {

		Employee updatedEmployee = hrService.linkDocumentsWithEmployee(an, code);

		return new ResponseEntity<Employee>(updatedEmployee, HttpStatus.OK);
	}

	@GetMapping("/employees")
	public ResponseEntity<List<ResponseEmployeeDTO>> getAllEmployee() {
		List<Employee> rawlist = hrService.getAllEmployees();
		
		List<ResponseEmployeeDTO> dtoList = new ArrayList<>();
		for (Employee e : rawlist) {
			dtoList.add(convertToDTO(e));
		}
		log.info("All employees extracted "+rawlist.size());
		return new ResponseEntity<List<ResponseEmployeeDTO>>(dtoList, HttpStatus.OK);
	}

	// 8085/hr/employee/techname?tn=aws
	@GetMapping("/employees/techname")
	public ResponseEntity<List<Employee>> getEmployeesBytechName(@RequestParam String tn) {
		List<Employee> list = hrService.getEmployeesByTechName(tn);
		return new ResponseEntity<List<Employee>>(list, HttpStatus.OK);
	}

	// 8085/hr/employee/techname?tn=aws
	@GetMapping("/employees/salary")
	public ResponseEntity<List<Employee>> getEmployeesBySalaryRange(
						@RequestParam(required = true)int s1,
						@RequestParam(required = true)int s2)
	{
		List<Employee> list = hrService.getEmployeeBySalaryRange(s1, s2);
		return new ResponseEntity<List<Employee>>(list, HttpStatus.OK);
	}

	
	
	@GetMapping("/employee/adhar/{adhar}")
	public ResponseEntity<Employee> getEmployeeByAdhar(@PathVariable int adhar)
	{
		Employee e = hrService.getEmployeeByAdharNumber(adhar);
		return new ResponseEntity<Employee>(e,HttpStatus.OK);
	}
	
	
	
	
	
}// end class




















package com.mkj.app.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mkj.app.dto.ResponseEmployeeDTO;
import com.mkj.app.dto.ResponseProjectDTO;
import com.mkj.app.entity.Employee;
import com.mkj.app.entity.Project;
import com.mkj.app.service.hrservice.ProjectService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/pm")
public class ProjectController {

	@Autowired
	ProjectService projectService;
	
	public ProjectController() {
		System.out.println("Project controller constructor");
	}

	
	@PostMapping("/project")
	public String saveProject(@RequestBody Project p)
	{
		System.out.println("-->> Project create : "+p);
		return projectService.createProject(p);
	}
	
	@GetMapping("/project/{code}")
	public ResponseEntity<?> getProjectbyCode(@PathVariable int code)
	{
		
		Project p =  projectService.extractProjectByCode(code);
		if(p!=null)
		{
			
			List<ResponseEmployeeDTO> employeeDTOs = p.getAllEmployees().stream()
	                .map(emp -> 
	                {
	                    ResponseEmployeeDTO dto = new ResponseEmployeeDTO(emp.getEmpCode(), emp.getEmpName(), emp.getDesignation());

	                  
	                    dto.add(linkTo(methodOn(HRController.class).getEmployeebyId(emp.getEmpCode())).withSelfRel());
	                    return dto;
	                })
	                .toList();
			
			
			ResponseProjectDTO dto = new ResponseProjectDTO();
			dto.setPcode(p.getPcode());
			dto.setPname(p.getProjectName());
			dto.setAllEmpDTO(employeeDTOs);
			
			return new ResponseEntity<>(dto,HttpStatus.OK);
			
		}
		return new ResponseEntity<>("Internal Error",HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
	@PutMapping("/project/link")
	public String linkEmployeeWithProject(@RequestParam int pcode,
										  @RequestParam int ecode)
	{
		
		String msg = projectService.linkEmployeeWithProject(pcode, ecode);
		
		return msg;
	}
	
	@GetMapping("/{pcode}/employees")
	public ResponseEntity<?> getEmployeesByProjectCode(@PathVariable int pcode)throws Exception
	{
		ResponseEntity<List<Employee>> respEntity = null;
		
		if(pcode>0)
		{
			List<Employee> list = projectService.getEmployeesByProjectCode(pcode);
			if( list==null ||  list.size()==0 || list.isEmpty() == true )
			{
				throw new Exception("No Employee Associated with Project "+pcode);
			}
			else {
				respEntity = new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
			}
		}
		else
		{
			throw new IllegalArgumentException("Invalid Project Code "+pcode);
		}
		return (respEntity != null) ? respEntity : new ResponseEntity<>("Invalid Project Code "+pcode,HttpStatus.NOT_FOUND);
	}
	
}//end class








































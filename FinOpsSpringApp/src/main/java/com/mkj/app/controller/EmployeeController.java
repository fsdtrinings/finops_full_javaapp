package com.mkj.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mkj.app.dto.ResponseEmployeeDTO;
import com.mkj.app.dto.ResponseProjectDTO;
import com.mkj.app.entity.Employee;
import com.mkj.app.entity.KYCDocuments;
import com.mkj.app.entity.Profile;
import com.mkj.app.entity.Project;
import com.mkj.app.service.hrservice.HrEmployeeService;

import org.springframework.web.bind.annotation.RequestBody;

/*For hateoas*/
import org.springframework.hateoas.Link;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@RestController
@RequestMapping("/emp")
public class EmployeeController {

	@Autowired
	HrEmployeeService empService;
	
	private static final Logger log = LoggerFactory.getLogger(HRController.class);
	
	
	@GetMapping("/{empcode}")
	@PreAuthorize("#empcode == authentication.name")
	public ResponseEntity<?> getEmployeeByEmpCode(@PathVariable int empcode)throws Exception
	{
		Employee e =  empService.getEmployee(empcode);
		ResponseEntity<ResponseEmployeeDTO> re = null;
		if(e!=null)
		{
			ResponseEmployeeDTO dto = new ResponseEmployeeDTO
					(empcode, e.getEmpName(), e.getDesignation());
			
			Link selfLink = linkTo(methodOn(EmployeeController.class)
	                .getEmployeeByEmpCode(empcode))
	                .withSelfRel();

	        Link profileLink = linkTo(methodOn(EmployeeController.class)
	                .getEmployeeProfile(empcode))
	                .withRel("profile");

	        Link projectLink = linkTo(methodOn(EmployeeController.class)
	                .getEmployeeProject(empcode))
	                .withRel("project");

	        Link docsLink = linkTo(methodOn(EmployeeController.class)
	                .getEmployeeDocuments(empcode))
	                .withRel("kyc-documents");

	        dto.add(selfLink, profileLink, projectLink, docsLink);
		
			re = new ResponseEntity<ResponseEmployeeDTO>(dto,HttpStatus.OK);
			log.info("/emp/"+empcode+" called and response of dto "+dto.toString());
		}
		else
		{
			log.error("FATEL Exception throw Invalid empcode "+empcode+" or server Exception ");
			throw new Exception("Invalid empcode or server Exception ");
		}
		
		return re;
	}


	@PostMapping("/{empcode}/profile")
    public ResponseEntity<?> createProfile(@RequestBody Profile profile,@PathVariable  int empcode)throws Exception
    {
		System.out.println(" --->> Inside create profile controller "+profile);
		if(profile!=null && empcode>1099) // as employee empcode starts from 1100 onwards
		{
			Employee e =  empService.createProfileByEmployee(profile, empcode);
			return new ResponseEntity<>(e,HttpStatus.OK);
		}
		
		return new ResponseEntity<>("Error, Either profile "+profile.toString()+" is not valid or EmpCode "+empcode+" is Available ",HttpStatus.INTERNAL_SERVER_ERROR);
    }
	
	
	
	@GetMapping("/{empcode}/profile")
    public ResponseEntity<Profile> getEmployeeProfile(@PathVariable int empcode) {
        Profile profile = empService.getEmployeeProfile(empcode);
        return new ResponseEntity<>(profile, HttpStatus.OK);
    }

    @GetMapping("/{empcode}/project")
    public ResponseEntity<?> getEmployeeProject(@PathVariable int empcode) {
        Project p = empService.getEmployeeProject(empcode);
     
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

    @GetMapping("/{empcode}/doc")
    public ResponseEntity<KYCDocuments> getEmployeeDocuments(@PathVariable int empcode) {
        Employee e = empService.getEmployee(empcode);
        KYCDocuments docs = e.getEmpDocs();
        return new ResponseEntity<>(docs, HttpStatus.OK);
    }
}

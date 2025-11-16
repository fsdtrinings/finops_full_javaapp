package com.mkj.app.service.hrservice;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mkj.app.entity.Employee;
import com.mkj.app.entity.Project;

@Service
public interface ProjectService {

	public String createProject(Project project);
	public Project extractProjectByCode(int pcode);
	public String linkEmployeeWithProject(int pcode,int empCode);
	
	public List<Employee> getEmployeesByProjectCode(int pcode);
	
}

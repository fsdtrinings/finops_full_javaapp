package com.mkj.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.mkj.app.entity.Employee;
import com.mkj.app.repository.hrrepo.HREmployeeRepository;


public class EmployeeSeeder 
{

	@Autowired
	HREmployeeRepository empRepo;

	
	public void seed()
	{
		Employee e1 = new Employee();
		e1.setEmpName("Ramesh Kumar");
		e1.setRole("employee");
		e1.setSalary(5000);
		e1.setDesignation("Developer");
		e1.setPassword("a");
		e1.setTechName("Java");
		
		Employee e2 = new Employee();
		e2.setEmpName("Suresh Kumar");
		e2.setRole("pm");
		e2.setSalary(15000);
		e2.setDesignation("Project Manager");
		e2.setPassword("a");
		e2.setTechName("PMP Certified");
		
		Employee e3 = new Employee();
		e3.setEmpName("Neha");
		e3.setRole("hr");
		e3.setSalary(5000);
		e3.setDesignation("hr");
		e3.setPassword("a");
		e3.setTechName("HR-MBA");
		
		Employee e4 = new Employee();
		e4.setEmpName("Lokesh Kumar");
		e4.setRole("employee");
		e4.setSalary(5000);
		e4.setDesignation("Developer");
		e4.setPassword("a");
		e4.setTechName("Java");
		
		Employee e5 = new Employee();
		e5.setEmpName("Mahesh Kumar");
		e5.setRole("employee");
		e5.setSalary(5000);
		e5.setDesignation("Developer");
		e5.setPassword("a");
		e5.setTechName("Cloud");
		
		Employee e6 = new Employee();
		e6.setEmpName("Kavita");
		e6.setRole("employee");
		e6.setSalary(5000);
		e6.setDesignation("tester");
		e6.setPassword("a");
		e6.setTechName("Selenium-Testing");
		
		Employee e7 = new Employee();
		e7.setEmpName("Jenny");
		e7.setRole("employee");
		e7.setSalary(5000);
		e7.setDesignation("tester");
		e7.setPassword("a");
		e7.setTechName("Manual testing");
		
		Employee e8 = new Employee();
		e8.setEmpName("Kalpna");
		e8.setRole("employee");
		e8.setSalary(12000);
		e8.setDesignation("consultant");
		e8.setPassword("a");
		e8.setTechName("Full Stack Developer");
		
		Employee e9 = new Employee();
		e9.setEmpName("Amit");
		e9.setRole("employee");
		e9.setSalary(4000);
		e9.setDesignation("front end developer");
		e9.setPassword("a");
		e9.setTechName("React Engineer");
		
		Employee e10 = new Employee();
		e10.setEmpName("Anoop");
		e10.setRole("employee");
		e10.setSalary(4000);
		e10.setDesignation("front end developer");
		e10.setPassword("a");
		e10.setTechName("Angular Engineer");
		
		
		
		empRepo.save(e1);
		empRepo.save(e2);
		empRepo.save(e3);
		empRepo.save(e4);
		empRepo.save(e5);
		empRepo.save(e6);
		empRepo.save(e7);
		empRepo.save(e8);
		empRepo.save(e9);
		empRepo.save(e10);
		
		
		
		
		
		
		
		
		
		
	}
}

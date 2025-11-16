package com.mkj.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.mkj.app.entity.Project;
import com.mkj.app.repository.hrrepo.ProjectRepository;


public class ProjectSeeder {

	@Autowired
	ProjectRepository prepo;

	
	public void seed(){
	
		Project p1 = new Project("ABC-Bank");
		prepo.save(p1);
		Project p2 = new Project("Delta-Airways");
		prepo.save(p2);
		
		
	}
}

package com.mkj.app.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Project {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pro_seq")
	@SequenceGenerator(
	    name = "pro_seq",
	    sequenceName = "project_sequence",
	    initialValue = 700,
	    allocationSize = 1
	)
	private int pcode;
	
	@JsonProperty("projectName")
	private String projectName;
	
	@OneToMany(mappedBy = "project",cascade = CascadeType.ALL)
	@JsonManagedReference // parent entity
	private List<Employee> allEmployees;

	public Project(String projectName) {
		super();
		this.projectName = projectName;
	}

	

}

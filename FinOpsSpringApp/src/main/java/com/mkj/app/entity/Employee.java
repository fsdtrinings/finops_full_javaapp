package com.mkj.app.entity;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
//@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Schema(description = "Details about the Employee class in the system")
public class Employee 
{


	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq")
	@SequenceGenerator(
	    name = "emp_seq",
	    sequenceName = "emp_sequence",
	    initialValue = 1100,
	    allocationSize = 1
	)
	@Schema(description = "Employee code , Unique identification of an employee")
	private int empCode;
	
	
	private String password;
	private String role = "employee";
	
	private String empName;
	
	@Schema(description = "Value [java , SFDC , AWS]")
	private String techName;
	
	@Schema(description = "Value [developer , associate , consultant, Project Manager]")
	private String designation;
	
	private int salary;
	
	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "docid")
	private KYCDocuments empDocs;
	
	@OneToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "profileId")
	@JsonManagedReference
	private Profile profile;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="projectid")
	@JsonBackReference // as employee is the child of project : Project has employees
	private Project project;



	public Employee(int i, Object object, Object object2, Object object3, int j, Object object4, Object object5,
			Object object6) {
		// temporary just to avoid the error in test class 
	}



	@Override
	public String toString() {
		return "Employee [empCode=" + empCode + ", password=" + password + ", role=" + role + ", empName=" + empName
				+ ", techName=" + techName + ", designation=" + designation + ", salary=" + salary + "]";
	}
	

	
}//end class















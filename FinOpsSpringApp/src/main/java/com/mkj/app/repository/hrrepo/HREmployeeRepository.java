package com.mkj.app.repository.hrrepo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.mkj.app.entity.Employee;
import com.mkj.app.entity.Profile;
import com.mkj.app.entity.Project;

@Repository
public interface HREmployeeRepository extends JpaRepository<Employee, Integer>
{

	/*findBy<PropertyName>*/
	
	// select * from employee where techname = ?
	public List<Employee> findByTechName(String techName);
	
	public List<Employee> findBySalaryBetween(int s1,int s2);
	
	// public List<Employee> findByTechNameAndDesignation(String techname,String designation);
	
	// public List<Employee> findBySalaryGreaterThan(int amount);
	
	// select * from employee where name like "x%";
	// public List<Employee> findByEmpNameContaining(String stringToken); "%x%"
	// public List<Employee> findByEmpNameStartsWith(String stringToken);  "x%"
	// public List<Employee> findByEmpNameEndWith(String stringToken); "%x"
	
	
	/*countBy<properyname>*/
	// public int countByEmployee();
	// public int countByTechName(String techname);
	
	
	// boolean 
	// public boolean    isNull or isNotNull
	// public boolean findByTechNameisNull();


	// Inner Query for Employee <-> KYCDocument 
	//  get Employee based on AdharNumber = ?
	public Employee findByEmpDocsAdharNumber(int filterAdharNumber);
	
	
	/* Both the methods name are same , so they cause error in the code*/
	@Query("SELECT e.profile FROM Employee e WHERE e.empCode = :empCode")
	public Profile findProfileByEmpCode(int empCode);
	@Query("SELECT e.project FROM Employee e WHERE e.empCode = :empCode")
    public Project findProjectByEmpCode(int empCode);
	

	

}//end class




















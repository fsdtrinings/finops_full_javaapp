package com.mkj.app.repository.hrrepo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.mkj.app.entity.Employee;
import com.mkj.app.entity.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Integer> 
{
	@Query("SELECT e FROM Employee e WHERE e.project.pcode = :pcode")
	public List<Employee> findByProjectPcode(int pcode);
}

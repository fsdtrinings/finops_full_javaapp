package com.mkj.app.service.hrservice;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mkj.app.entity.Employee;
import com.mkj.app.entity.KYCDocuments;
import com.mkj.app.entity.Profile;
import com.mkj.app.entity.Project;
import com.mkj.app.repository.hrrepo.DocumentRepository;
import com.mkj.app.repository.hrrepo.HREmployeeRepository;
import com.mkj.app.repository.hrrepo.ProfileRepository;
import com.mkj.app.repository.hrrepo.ProjectRepository;

@Service
public class HREmployeeServiceImpl implements HrEmployeeService {
	@Autowired
	HREmployeeRepository hrRepo;

	@Autowired
	DocumentRepository docRepo;
	
	@Autowired
	ProfileRepository profileRepo;
	
	@Autowired
	ProjectRepository projectRepo;

	@Override
	@Transactional
	public String saveEmployee(Employee e) {
		if (e != null) {
			Employee savedEmployee = hrRepo.save(e); // 3000
			return savedEmployee.getEmpName()+" Saved , employee code is :- "+savedEmployee.getEmpCode()+" ";
			
		} else {                                             // 3000
			throw new NullPointerException("Obj is null");
		}

	}

	@CacheEvict(value = "empCache", allEntries = true)
	public void clearCache() {

	}

	

	
	@Override
	//@Cacheable(value = "empCache", key = "#code")
	public Employee getEmployee(int code)
	{
		if (code > 0) 
		{
			Employee savedEmployee = hrRepo.findById(code).orElse(null);
			
			if(savedEmployee != null)
			{
				return savedEmployee;
			}
		}
		return null;
		
	}

	@Override
	public String updateSalary(int empcode, float percentage) throws IllegalArgumentException {
		
		Employee savedEmployee = getEmployee(empcode);
		String status = "Salary not Updated";
		
		int salary = savedEmployee.getSalary();
		if(salary<20000 & percentage<10)
		{
			int hike = (int)(salary*percentage);
			int newSalary = salary+hike;
			savedEmployee.setSalary(newSalary);
			status = "Salary Updated";
		}
		
		return savedEmployee.getEmpCode()+" "+status +" "+savedEmployee.getSalary();
	}
	
	
	

	@Override
	public KYCDocuments getDocs(int adharNumber) {
		Optional<KYCDocuments> savedDocs = docRepo.findById(adharNumber);
		return savedDocs.get();
	}
	@Override
	public Employee getEmployeeByAdharNumber(int adharNumber) {
		Employee e = hrRepo.findByEmpDocsAdharNumber(adharNumber);
		return e;
	}
	
	@Override
	@Transactional
	public String uploadDocs(KYCDocuments docs,int emocode)
	{

		KYCDocuments savedDocs = docRepo.save(docs);
		
		if(savedDocs!=null)
		{
			Employee savedEmployee = getEmployee(emocode);
			savedEmployee.setEmpDocs(savedDocs); // called update query for us
			
			return "Documents Uploaded for Employee "+savedEmployee.getEmpCode()+" "+savedEmployee.getEmpName();
		}
		return null;
	}
	@Override
	@Transactional
	public Employee linkDocumentsWithEmployee(int adharNumber, int empCode)throws IllegalArgumentException
	{
		Employee savedEmployee = getEmployee(empCode);
		KYCDocuments doc = getDocs(adharNumber);
		if(savedEmployee != null && doc != null)
		{
			savedEmployee.setEmpDocs(doc); // called update query for us
			return savedEmployee;
		}
		else
		{
			throw new IllegalArgumentException("Null Value Found");
		}
	}

	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> list = hrRepo.findAll();

		return list;
	}

	@Override
	public List<Employee> getEmployeesByTechName(String techName) {
		return hrRepo.findByTechName(techName);
	}

	@Override
	public List<Employee> getEmployeeBySalaryRange(int s1, int s2) {

		List<Employee> list = hrRepo.findBySalaryBetween(s1, s2);

		return list;
	}

	@Override
	public Profile getEmployeeProfile(int pcode) {
		return hrRepo.findProfileByEmpCode(pcode);
	}

	@Override
	public Project getEmployeeProject(int pcode) {
		return hrRepo.findProjectByEmpCode(pcode);
	}

	@Override
	@Transactional
	public Employee createProfileByEmployee(Profile profile, int empcode) {
		
		Profile savedprofile = profileRepo.save(profile);
		
		if(savedprofile!=null)
		{
			Employee savedEmployee = getEmployee(empcode);
			savedEmployee.setProfile(savedprofile);
			
			return savedEmployee;
		}
		return null;
		
	}

	@Override
	@Transactional
	public Employee updateProfileByEmployee(Profile profile, int empcode) {
		
		Employee savedEmployee = getEmployee(empcode);
		
		if(savedEmployee!=null)
		{
			
			savedEmployee.setProfile(profile);
			
			return savedEmployee;
		}
		
		
		return null;
	}
	
	

	
}// end class

package com.mkj.app.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mkj.app.entity.Employee;
import com.mkj.app.repository.hrrepo.HREmployeeRepository;

import org.springframework.security.core.userdetails.UserDetailsService;

@Service
public class AppUserService implements UserDetailsService{

	
	@Autowired
	private HREmployeeRepository empRepo;

	@Override  // from UserDetailsService
	public UserDetails loadUserByUsername(String username) throws 
	      UsernameNotFoundException , NumberFormatException
	{
		
		int empCode = Integer.parseInt(username);
		return loadEmployeeByEmployeeCode(empCode);
	}
	
	public UserDetails loadEmployeeByEmployeeCode(int empCode)throws UsernameNotFoundException , NumberFormatException
	{
		Employee user =  empRepo.findById(empCode).get();
		
		System.err.println("--------Inside App User ServiceImpl , Load user ---------- ");
		System.err.println(" Argument :- "+empCode);
		System.err.println(" From Database "+user);
		
		return new MyUserDetails(user);
	}
	
}



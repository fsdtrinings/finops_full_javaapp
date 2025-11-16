package com.mkj.app.jwt;

import java.util.Arrays;
import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.mkj.app.entity.Employee;

public class MyUserDetails implements UserDetails {
	
	private Employee user;
	
	public MyUserDetails(Employee e) {
		super();
		this.user = e;
	}
	public MyUserDetails() {	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		//String authority = user.getRole();
		
		SimpleGrantedAuthority a = new SimpleGrantedAuthority(user.getRole());
		System.err.println("--->> Inside MyUserDetails class :- "+a.getAuthority());
		return Arrays.asList(a);
      
	}
	@Override
	public String getPassword() {
		String password = user.getPassword();
		return password;
	}
	@Override
	public String getUsername() {
		String username = user.getEmpCode()+"";
		return username;
	}

	@Override
	public boolean isAccountNonExpired() {		return true;	}

	@Override
	public boolean isAccountNonLocked() {	return true; }

	@Override
	public boolean isCredentialsNonExpired() {		return true;}

	@Override
	public boolean isEnabled() {	return true;	}

	
}


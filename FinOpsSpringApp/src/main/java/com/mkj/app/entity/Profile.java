package com.mkj.app.entity;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Profile {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int profileId;
	
	
	private String education;
	private long phoneNumber;
	private String email;
	private String personalEmail;
	private String fulladdress;
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate dob;
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate doj;

}

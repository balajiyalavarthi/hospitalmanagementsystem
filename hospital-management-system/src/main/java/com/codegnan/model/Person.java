package com.codegnan.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@Inheritance(strategy = InheritanceType.JOINED)
@Entity

/*
 * Person entity acts as parent class of Doctor, Patient, Visitors Entities.
 */
public class Person {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Integer id;
	
	@NotBlank(message = "Name must not be empty")
	private String name;
	
	@NotBlank(message = "Gender must not be empty")
	private String gender;
	
	@Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")

	private String phoneNumber;
	
	@Email(message = "Email must be valid")
	private String email;
	
	
	public Person(String name, String gender, String phoneNumber, String email) {
		super();
		this.name = name;
		this.gender = gender;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}
	
	
}

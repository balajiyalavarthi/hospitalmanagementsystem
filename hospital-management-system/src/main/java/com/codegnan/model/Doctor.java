package com.codegnan.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Entity
public class Doctor extends Person{
	
	@NotBlank(message = "specilization must not be empty")
	private String specilization;
	@NotBlank(message = "qualification must not be empty")
	private String qualification;
	@Min(value = 1, message = "Experience must be >= 1")
	private Integer experience;
	
	@Min(value = 0, message = "Salary must be positive")
	private Double salary;
	
	@OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Visit> visits;
}

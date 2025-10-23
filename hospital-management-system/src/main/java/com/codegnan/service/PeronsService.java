package com.codegnan.service;

import java.util.List;

import com.codegnan.model.Person;

public interface PeronsService {
	
	public Person save(Person person);
	
	public Person update(Integer id, Person person);

	public Person findById(Integer id);

	public List<Person> viewAllPerons();

	public void deleteById(Integer Id);
	
}

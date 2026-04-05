package com.practice.books.dao;

import java.util.List;

import com.practice.books.entity.Employee;

public interface EmployeeDAO {

	
	List<Employee> findAll();
	
	Employee findById(long theId);
	
	Employee save(Employee theEmployee);
	
	void deleteById(long theId);
	
}

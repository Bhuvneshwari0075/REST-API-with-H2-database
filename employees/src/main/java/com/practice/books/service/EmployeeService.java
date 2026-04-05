package com.practice.books.service;

import java.util.List;

import com.practice.books.entity.Employee;
import com.practice.books.request.EmployeeRequest;

public interface EmployeeService {

	
	List<Employee> findAll();
	
	Employee findById(long theId);
	
	Employee save(EmployeeRequest theEmployeeRequest);
	Employee update(long id, EmployeeRequest employeeRequest);
	
	Employee convertToEmployee(long id, EmployeeRequest employeeRequest);
	
	void deleteById(long theId);
	
	
}

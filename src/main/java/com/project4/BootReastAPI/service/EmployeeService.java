package com.project4.BootReastAPI.service;

import java.util.List;

import com.project4.BootReastAPI.model.Employee;

public interface EmployeeService {

	Employee saveEmployee(Employee emp);
	
	List<Employee> getAllEmployee();
	
	Employee getEmployeeById(Long id);

	Employee updateEmployee(Employee emp, Long id);
	
	void deleteEmployee(Long id);
}





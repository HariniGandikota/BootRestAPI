package com.project4.BootReastAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project4.BootReastAPI.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}

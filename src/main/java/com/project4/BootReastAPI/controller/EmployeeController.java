package com.project4.BootReastAPI.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // Covers Get, Post, Put, Delete

import com.project4.BootReastAPI.model.Employee;
import com.project4.BootReastAPI.service.EmployeeService;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService eserv;

    public EmployeeController(EmployeeService eserv) {
        this.eserv = eserv;
    }

    @PostMapping("/save")
    public ResponseEntity<Employee> saveEmployees(@RequestBody Employee emp) {
        return new ResponseEntity<>(eserv.saveEmployee(emp), HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public List<Employee> getAllEmployees() {
        return eserv.getAllEmployee();
    }

    @GetMapping("/get/{eid}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("eid") Long eid) {
        Employee employee = eserv.getEmployeeById(eid);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @PutMapping("/update/{eid}")
    public ResponseEntity<Employee> updateEmployeeById(@PathVariable Long eid,@RequestBody Employee emp) {
        return new ResponseEntity<Employee>(eserv.updateEmployee(emp, eid), HttpStatus.OK);
    }
    @DeleteMapping("delete/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long id){
		//delete employee by id
		eserv.deleteEmployee(id);
		
		return new ResponseEntity<String>("Employee deleted sucessfully!. ",HttpStatus.OK);
	}
}

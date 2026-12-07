package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.exception.EmployeeServiceException;
import com.example.demo.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	EmployeeService employee;
	
	@PostMapping("addEmployee")
	ResponseEntity saveEmployee(@RequestBody Employee e)
	{
		
			employee.addEmployee(e);
		return new ResponseEntity(HttpStatus.OK);
	}
	
	@DeleteMapping("deleteEmp/{id}")
	String deleteEmployee(@PathVariable int id)
	{
		employee.deleteEmp(id);
		return "Deleted";
	}
	
	@DeleteMapping("deleteAllEmp")
	String deleteAll()
	{
		employee.deleteAll();
		return "Delete All";
	}
	
	@GetMapping("getEmp/{id}")
	ResponseEntity<Employee> getEmp(@PathVariable int id)
	{
		
			return new ResponseEntity(employee.getEmp(id), HttpStatus.OK);}
	
}

package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.exception.EmployeeServiceException;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	EmployeeRepository emp;
	
	@Override
	public void addEmployee(Employee e) {
		
		isValid(e.getId());
//		if(e.getId()<100)
//		{
//			throw new EmployeeServiceException("Invalid id", HttpStatus.BAD_REQUEST);
//		}
		
		isExists(e.getId());
//		if(emp.existsById(e.getId()))
//		{
//			throw new EmployeeServiceException("Exists alraedy", HttpStatus.CONFLICT);
//		}
		emp.save(e);
		
	}
	
	private boolean isValid(int id)
	{
		if(id<100)
		{
			throw new EmployeeServiceException("Invalid id", HttpStatus.BAD_REQUEST);
		}
		return true;
	}
	
	private boolean isExists(int id)
	{
		if(emp.existsById(id))
		{
			throw new EmployeeServiceException("Exists alraedy", HttpStatus.CONFLICT);
		}
		return false;
	}

	@Override
	public void deleteEmp(int id) {
		emp.deleteById(id);
		
	}

	@Override
	public Employee getEmp(int id) {
		Optional<Employee> o = emp.findById(id);
		
		if(o.isEmpty())
		{
			throw new EmployeeServiceException("Student is not present", HttpStatus.BAD_REQUEST);
		}
		return o.get();
		
	}

	@Override
	public void deleteAll() {
		emp.deleteAll();
		
	}

}

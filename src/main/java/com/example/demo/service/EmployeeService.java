package com.example.demo.service;

import com.example.demo.entity.Employee;

public interface EmployeeService {
void addEmployee(Employee e);

void deleteEmp(int id);

Employee getEmp(int id);

void deleteAll();
}

package com.demo.service;

import java.util.List;

import com.demo.model.Employee;

public interface EmployeeService {

	Employee addEmployee(Employee emp);

	Employee updateEmployee(Long empid, Employee emp);

	Employee getEmployeeById(Long empid);

	void deleteEmployeeById(Long empid);

	List<Employee> getAllEmployees();
}

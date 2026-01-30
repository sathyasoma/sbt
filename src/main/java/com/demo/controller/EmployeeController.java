package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Employee;
import com.demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/emp") //classlevelUrl
public class EmployeeController {

	//injecting service layer object by using constructor injection
	private EmployeeService service;
	
	@Autowired
	public EmployeeController(EmployeeService service) {
		this.service=service;
	}
	
	//create a new Employee
	@PostMapping("/add")  //http://localhost:7866/api/emp/add
	public ResponseEntity<Employee> addEmployee(@Valid @RequestBody Employee emp)
	{
		Employee saved=service.addEmployee(emp);
		return new ResponseEntity<>(saved,HttpStatus.CREATED);
	}
	
	//update Employee 
	@PutMapping("/{id}") //http://localhost:7866/api/emp/{id}
	public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id,
			@Valid @RequestBody Employee emp)
	{
		Employee updated=service.updateEmployee(id, emp);
		return  ResponseEntity.ok(updated);
	}
	//getEmployeeById
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id)
	{
		Employee emp=service.getEmployeeById(id);
		return ResponseEntity.ok(emp);
	}
	//delete request 
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployeeById(@PathVariable("id") Long id)
	{
		service.deleteEmployeeById(id);
		return ResponseEntity.noContent().build();
	}
	
	//getall
	@GetMapping("/getAll") //http://localhost:7866/api/emp/getAll
	public ResponseEntity<List<Employee>> getAllEmployees()
	{
		List<Employee> list=service.getAllEmployees()	;
		return ResponseEntity.ok(list);
	}
}

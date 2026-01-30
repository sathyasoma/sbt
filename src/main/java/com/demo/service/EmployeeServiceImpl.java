package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.EmployeeDao;
import com.demo.exceptions.ResourseNotFoundException;
import com.demo.model.Employee;
@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	//injection dao object by using constructior injecton
	
	private EmployeeDao dao;
	
	@Autowired
	public EmployeeServiceImpl(EmployeeDao dao) {
		this.dao=dao;
	}

	@Override
	public Employee addEmployee(Employee emp) {
		
		return dao.save(emp);
	}

	@Override
	public Employee updateEmployee(Long empid, Employee emp) {
		
		Employee exist=dao.findById(empid).orElseThrow(
				()->new ResourseNotFoundException("employee not found"+empid)
				);
		exist.setEmpname(emp.getEmpname());
		exist.setEmpsal(emp.getEmpsal());
		exist.setEmpadd(emp.getEmpadd());
		return dao.save(exist);
	}

	@Override
	public Employee getEmployeeById(Long empid) {
		
		return dao.findById(empid).get();
	}

	@Override
	public void deleteEmployeeById(Long empid) {
		dao.deleteById(empid);
		
	}

	@Override
	public List<Employee> getAllEmployees() {
		return dao.findAll();
	}

}

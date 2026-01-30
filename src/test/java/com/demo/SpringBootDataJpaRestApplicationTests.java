package com.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.demo.dao.EmployeeDao;
import com.demo.model.Employee;
import com.demo.service.EmployeeServiceImpl;


class TestEmployeeServiceImpl {

	@Mock  //duplicate layer of dao object is created
	private EmployeeDao dao;
	
	@InjectMocks //dao object or all objects are injected inside service layer
	private EmployeeServiceImpl service;
	
	private Employee emp;
	
	@BeforeEach //FOR EACH TEST CASE WILL BE EXECUTED
	void setUP()
	{
		MockitoAnnotations.openMocks(this);
		emp= new Employee();
		emp.setEmpid(1L);
		emp.setEmpname("keerthi");
		emp.setEmpsal(30000L);
		emp.setEmpadd("kochi");
	}
	
	@Test
	void testAddEmployee()
	{
		when(dao.save(emp)).thenReturn(emp);
		Employee result=service.addEmployee(emp);
		
		assertNotNull(result); //CHECKING THE OBJECT IS NULL OR NOT
		assertEquals("keerthi", result.getEmpname());
		verify(dao,times(1)).save(emp);
	}

	//update
	@Test
	void testUpdateEmployee()
	{
		Employee updated= new Employee();
		updated.setEmpname("bahubali");
		updated.setEmpsal(45000L);
		updated.setEmpadd("mahishmathi");
		
		when(dao.findById(1L)).thenReturn(Optional.of(emp));
		when(dao.save(any(Employee.class))).thenReturn(updated);
		
		Employee result=service.updateEmployee(1L,updated);
		assertEquals("bahubali", result.getEmpname());
		
		verify(dao).findById(1L);
		verify(dao).save(emp);
		
	}
	//getEmployee
	@Test
	void testGetEmployeeById()
	{
		
		when(dao.findById(1L)).thenReturn(Optional.of(emp));
		
		Employee result=service.getEmployeeById(1L);
		
		assertEquals("keerthi", result.getEmpname());
		
		verify(dao).findById(1L);
	}
	
	//delete
	@Test
	void testDeleteById()
	{
		doNothing().when(dao).deleteById(1L);
		
		service.deleteEmployeeById(1L);
		
		verify(dao).deleteById(1L);
	}
	
	//getAll  when records morethan number check based on condtion
}

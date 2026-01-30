package com.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name="emp37")
@Data
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long empid;
	@NotBlank(message="employee name is required")
	private String empname;
	@Min(value=1000,message="minimum salary should be >1000")
	private Long empsal;
	@NotBlank(message="employee address is required")
	private String empadd;
}

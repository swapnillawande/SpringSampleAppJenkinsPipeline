package com.swappy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.swappy.entities.Employee;


public interface EmployeeService {

	public List<Employee> getAllEmployees();
}

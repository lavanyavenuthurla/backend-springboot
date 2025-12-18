package com.example.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Employee;
import com.example.repository.EmployeeRepository;


@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository repo;
	
	public Employee addEmployee(Employee e) {
		return repo.save(e);
	}
	public List<Employee> getAllEmployee(Employee e) {
		return repo.findAll();
		
	}


}

package com.erencoskun.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erencoskun.model.Employee;
import com.erencoskun.repository.EmployeeRepository;

@Service
public class EmployeeService {

	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	
	
	public List<Employee> getAllEmployeesList(){
		
		return employeeRepository.getAllEmployeeList();
		
	}
	
	public Employee getEmployeeById(String id) {
		return employeeRepository.getEmployeeById(id);
	}
	
	public List<Employee> getEmployeeWithParams(String firstName,String lastName){
		return employeeRepository.getEmployeeWithParams(firstName, lastName);
	}
	
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.saveEmployee(employee);
	}
	
	
	
}

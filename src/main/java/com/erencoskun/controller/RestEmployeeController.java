package com.erencoskun.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.erencoskun.model.Employee;
import com.erencoskun.services.EmployeeService;

@RestController
@RequestMapping("/rest/api/employee")
public class RestEmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping(path = "/list")
	public List<Employee> getAllEmployeeList(){
		
		return employeeService.getAllEmployeesList();
		
	}
	
	@GetMapping(path = "/list/{id}")
	public Employee getEmployeeById(@PathVariable(name="id",required=true) String id) {
		return employeeService.getEmployeeById(id);
		
	}
	@GetMapping(path = "/with-params")
	public List<Employee> getEmployeeWithParams(@RequestParam(name = "firstName")String firstName,
						
			@RequestParam(name="lastName") String lastName){
		
		System.out.println(firstName + " " + lastName);
	    return employeeService.getEmployeesByFirstNameAndLastName(firstName, lastName);

	}
	
}

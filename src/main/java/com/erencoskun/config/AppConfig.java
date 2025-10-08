package com.erencoskun.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.erencoskun.model.Employee;


@Configuration
public class AppConfig {

	@Bean
	public List<Employee> employeesList(){
		List<Employee> employeesList = new ArrayList<>();
		employeesList.add(new Employee("1","Eren","coskun"));
		employeesList.add(new Employee("2","gizem","coskun"));
		employeesList.add(new Employee("3","ceren","coskun"));
		employeesList.add(new Employee("4","ahmet","coskun"));
		employeesList.add(new Employee("5","Eren2","coskun"));
		employeesList.add(new Employee("6","gizem2","coskun"));
		employeesList.add(new Employee("7","ceren2","coskun"));
		employeesList.add(new Employee("8","ahmet2","coskun"));
		
		return employeesList;
	}
	
	
	
}

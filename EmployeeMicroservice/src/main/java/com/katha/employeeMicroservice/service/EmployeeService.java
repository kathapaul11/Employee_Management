package com.katha.employeeMicroservice.service;

import java.util.List;

import com.katha.employeeMicroservice.model.EmployeeDetails;
import com.katha.employeeMicroservice.model.UserDao;

public interface EmployeeService {

	//createEmployee
	//updateEmployee
	//get employee by Id
	//list of employee
	
	void createEmployee(UserDao user);
	void updateEmployee(UserDao user);
	void deleteEmployee(int id);
	List<EmployeeDetails> getallEmployee();
}


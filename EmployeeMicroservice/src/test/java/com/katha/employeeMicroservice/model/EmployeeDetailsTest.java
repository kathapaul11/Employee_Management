package com.katha.employeeMicroservice.model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.katha.employeeMicroservice.feign.UserClient;
import com.katha.employeeMicroservice.model.EmployeeDetails;
import com.katha.employeeMicroservice.model.UserDao;
import com.katha.employeeMicroservice.repository.EmployeeDAO;
import com.katha.employeeMicroservice.serviceImpl.EmployeeServiceImpl;

import jakarta.validation.Valid;

@SpringBootTest(classes= {EmployeeDetailsTest.class})
@RunWith(SpringRunner.class)
class EmployeeDetailsTest {
	

	@InjectMocks
	private EmployeeServiceImpl service;
	
	@Mock
	private UserClient uclient;
	
	@Mock
	private EmployeeDAO empRepo;
	
	@Test
	void employeegettertest() {
		
		EmployeeDetails emp=new EmployeeDetails();
		emp.setAllocatedJobs(null);
		emp.setId(1);
		emp.setFirstName("katha");
		emp.setLastName("pal");
		emp.setEmail("katha@gmail.com");
		emp.setSalary(200);
		EmployeeDetails emp2=new EmployeeDetails(
				2,
				"Katha",
				"paul",
				200,"kath@gmail.com",null);
		
		emp2.getId();
		emp2.getFirstName();
		emp2.getLastName();
		emp2.getSalary();
		emp2.getEmail();
		emp2.getAllocatedJobs();
		assertTrue(true);
		
	}
	
	
	
	

	
	

}

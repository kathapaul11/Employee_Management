package com.katha.employeeMicroservice.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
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

import com.katha.employeeMicroservice.controller.EmployeeMicroserviceController;
import com.katha.employeeMicroservice.controller.EmployeeMicroserviceControllerTest;
import com.katha.employeeMicroservice.feign.UserClient;
import com.katha.employeeMicroservice.model.EmployeeDetails;
import com.katha.employeeMicroservice.model.UserDao;
import com.katha.employeeMicroservice.repository.EmployeeDAO;
import com.katha.employeeMicroservice.serviceImpl.EmployeeServiceImpl;

import jakarta.validation.Valid;

@SpringBootTest(classes= {EmployeeMicroserviceControllerTest.class})
@RunWith(SpringRunner.class)
class EmployeeMicroserviceControllerTest {
	
	@InjectMocks
	 private EmployeeMicroserviceController empController;
	
	@Mock
	private UserClient uclient;
	
	@Mock
	private EmployeeServiceImpl service;

	@Mock
	private EmployeeDAO empRepo;
	
	@Test
	 void getAllEmployee() {
		
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		List<EmployeeDetails> empList= service.getallEmployee();
		List<EmployeeDetails> empList1=empController.getEmployeeDetails(token);
		assertEquals(empList, empList1);
	}
	@Test
	 void getAllEmployeefailed() {
		
		String token="token1";
		when(uclient.validate("token1")).thenReturn(false);
		List<EmployeeDetails> emptyList=new ArrayList<>();		
		List<EmployeeDetails> empList=empController.getEmployeeDetails(token);
		assertEquals(emptyList, empList);
	}
	
	@Test
	 void getEmployeebyId() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		EmployeeDetails emp=service.getEmployeeById(2);
		EmployeeDetails emp1= empController.getEmployeeDetailsById(token, 2);
		assertEquals(emp,emp1);
		
	}
	@Test
	 void getEmployeebyIdFailed() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(false);
		EmployeeDetails emp1= empController.getEmployeeDetailsById(token, 2);
		assertEquals(null,emp1);
		
	}
	
	@Test
	 void createEmployee() {
		UserDao user= new UserDao();
		user.setId(1);
		user.setFirstName("katha");
		user.setLastName("pal");
		user.setEmail("Katha@gmail.com");
		ResponseEntity<String> login= empController.createEmployee(user);
		assertEquals(200,login.getStatusCodeValue());
		
	}
	@Test
	 void modifyEmployee(){
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		UserDao user= new UserDao();
		user.setId(1);
		user.setFirstName("katha");
		user.setLastName("pal");
		user.setEmail("Katha@gmail.com");
		ResponseEntity<String> login= empController.modifyEmployee(token,user);
		assertEquals(200,login.getStatusCodeValue());	
		}
	
	@Test
	 void modifyEmployeeFailed(){
		String token="token1";
		when(uclient.validate("token1")).thenReturn(false);
		UserDao user= new UserDao();
		user.setId(1);
		user.setFirstName("katha");
		user.setLastName("pal");
		user.setEmail("Katha@gmail.com");
		ResponseEntity<String> login= empController.modifyEmployee(token,user);
		assertEquals(403,login.getStatusCodeValue());	
		}
		
	@Test
	 void deleteEmployee() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		ResponseEntity<String> login= empController.deleteEmployee(token, 2);
		assertEquals(200,login.getStatusCodeValue());
		}
	@Test
	 void deleteEmployeeFailed() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(false);
		ResponseEntity<String> login= empController.deleteEmployee(token, 2);
		assertEquals(403,login.getStatusCodeValue());
		}
	
	
	@Test
	 void addJob(){ 
		String token="token1";
	    when(uclient.validate("token1")).thenReturn(true);
	    String result1=service.addJob(token, 2, 65);
	    String result=empController.addJob(token, 2, 65);
		//assertTrue(result1.equals(result));
		}
	
	@Test
	 void addJobFailed(){ 
		String token="token1";
	    when(uclient.validate("token1")).thenReturn(false);
	    String result_L="Not Valid";
	    String result=empController.addJob(token, 2, 1);
	    assertEquals(result_L,result);
		}
	
	@Test
	 void updateSalary() {
		String token="token1";
	    when(uclient.validate("token1")).thenReturn(true);
	    empController.updateSalary(token, 2, 200);
	}
		

}

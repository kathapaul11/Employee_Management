package com.katha.employeeMicroservice.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.katha.employeeMicroservice.feign.UserClient;
import com.katha.employeeMicroservice.model.EmployeeDetails;
import com.katha.employeeMicroservice.model.UserDao;
import com.katha.employeeMicroservice.serviceImpl.EmployeeServiceImpl;

import jakarta.validation.Valid;

@CrossOrigin(origins ="http://localhost:4200",methods= {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE})
@RestController
public class EmployeeMicroserviceController {
	
	@Autowired
	private UserClient uclient;
	
	@Autowired
	private EmployeeServiceImpl service;
	
	
	@GetMapping("/EmployeeDetail")       //gets list of all employee details
	public List<EmployeeDetails> getEmployeeDetails(@RequestHeader(name="Authorization") String token1){
		List<EmployeeDetails> empList= new ArrayList<>();
		if(uclient.validate(token1)) {
		return service.getallEmployee();
	}
		return empList;
	}
	
	@GetMapping("/EmployeeDetail/{ID}")   //gets employee details for given ID
	public EmployeeDetails getEmployeeDetailsById(@RequestHeader(name="Authorization") String token1,@PathVariable int ID){
		
		if(uclient.validate(token1)) {
		return service.getEmployeeById(ID);
	}
		return null;
	}
	
	
	@PostMapping("/CreateEmployee")
	public ResponseEntity<String> createEmployee(@Valid @RequestBody UserDao user) {
		service.createEmployee(user);
		return new ResponseEntity<>("Employee Added!",HttpStatus.OK);
	}
	

	@PostMapping("/UpdateEmployee")
	public ResponseEntity<String> modifyEmployee(@RequestHeader(name="Authorization") String token1, @RequestBody UserDao user)
	{
		if(uclient.validate(token1)) {
			service.updateEmployee(user);
			return new ResponseEntity<>("Employee Updated!!!",HttpStatus.OK);
		}
		return new ResponseEntity<>("Access Denied",HttpStatus.FORBIDDEN);
	}

	@DeleteMapping("/DeleteEmployee/{id}")
	public ResponseEntity<String> deleteEmployee(@RequestHeader(name="Authorization") String token1,@PathVariable int id) {
		if(uclient.validate(token1)) {
			service.deleteEmployee(id);
			return new ResponseEntity<>("Employee Deleted!!!",HttpStatus.OK);
		}
		return new ResponseEntity<>("Access Denied",HttpStatus.FORBIDDEN);
	}
	
	@GetMapping("/addJob/{userId}/{jobId}")
	public String addJob(@RequestHeader(name="Authorization") String token1, @PathVariable int userId,@PathVariable int jobId )
	{
		if(uclient.validate(token1)) {
			return service.addJob(token1,userId,jobId);

		}
	return "Not Valid";
	}
	
	@PutMapping("/updateSalary/{userId}/{salary}")
	public void updateSalary(@RequestHeader(name="Authorization") String token1,@PathVariable int userId,@PathVariable int salary) {
		if(uclient.validate(token1)) {
		service.updateSalary(userId,salary);
	}
}
	
	
	
	

}

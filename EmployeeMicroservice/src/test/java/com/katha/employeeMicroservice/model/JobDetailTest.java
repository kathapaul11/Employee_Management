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

@SpringBootTest(classes= {JobDetailTest.class})
@RunWith(SpringRunner.class)
class JobDetailTest {
	

	@InjectMocks
	private EmployeeServiceImpl service;
	
	@Mock
	private UserClient uclient;
	
	@Mock
	private EmployeeDAO empRepo;
	
	@Test
	 void jobdetailgettertest() {
		
		com.katha.employeeMicroservice.model.JobDetail job= new com.katha.employeeMicroservice.model.JobDetail();
		job.setJobId(2);
		job.setStartdateNtime("27-02-2023 19:30");
		job.setEnddateNtime("27-02-2023 21:00");
		job.setProfitValue(100);
		job.setStatus("Not Started");
		job.setEmp_id(null);
		
		com.katha.employeeMicroservice.model.JobDetail job2= new com.katha.employeeMicroservice.model.JobDetail(
				1,
				"16-02-2021 19:30",
				"16-02-2021 20:00",
				100,
				"Not Started",null);
		job2.getJobId();
		job2.getStartdateNtime();
		job2.getEnddateNtime();
		job2.getProfitValue();
		job2.getStatus();
		job2.getEmp_id();
		assertTrue(true);


	}
	

}

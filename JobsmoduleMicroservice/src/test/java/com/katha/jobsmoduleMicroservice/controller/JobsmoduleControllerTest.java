package com.katha.jobsmoduleMicroservice.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertLinesMatch;
import static org.mockito.Mockito.when;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.batch.BatchProperties.Job;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.katha.jobsmoduleMicroservice.controller.JobModuleController;
import com.katha.jobsmoduleMicroservice.feign.EmployeeClient;
import com.katha.jobsmoduleMicroservice.feign.UserClient;
import com.katha.jobsmoduleMicroservice.model.JobDetail;
import com.katha.jobsmoduleMicroservice.repositories.JobsmoduleDAO;
import com.katha.jobsmoduleMicroservice.service.JobmoduleService;
import com.katha.jobsmoduleMicroservice.service.impl.JobmoduleServiceImpl;

@SpringBootTest(classes= {JobsmoduleControllerTest.class})
@RunWith(SpringRunner.class)
class JobsmoduleControllerTest {
	
	@InjectMocks
	JobModuleController jobController;

	@Mock
	UserClient uclient;
	@Mock
    EmployeeClient empclient;
	
	@Mock
	private JobmoduleService jobService1;
	
	@Mock
	private JobmoduleServiceImpl jobService;
	
	@Mock
	private JobsmoduleDAO jobRepo;
	
	@Test
	 void getAlljobs() {
		
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		List<JobDetail> joblist= jobService.getAllJobs(token);
		List<JobDetail> joblist1=jobController.getAllJobs(token);
		assertEquals(joblist, joblist1);
	}
	
	//getAlljob
	@Test
	 void getAllAvailablejobs() {

		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		List<JobDetail> joblist= jobService.getAvailableJobs(token);
		List<JobDetail> joblist1=jobController.getAvailableJobs(token);
		assertEquals(joblist, joblist1);
}
	
	//getJobbyId
	@Test
	 void getjobsbyId() {

		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		List<JobDetail> joblist= jobRepo.getJobsbyId(2);
		List<JobDetail> joblist1=jobController.getJobsbyId(token, 2);
		assertEquals(joblist, joblist1);
}
	
	@Test
	 void getjobsbyIdIfNULL() {

		String token="token1";
		when(uclient.validate("token1")).thenReturn(false);
		List<JobDetail> joblist1=jobController.getJobsbyId(token, 2);
		assertEquals(new ArrayList<>(), joblist1);
}
	
	//create job
	
	@Test
	 void createJob() throws ParseException{

		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		JobDetail job= new JobDetail();
		job.setStartdateNtime("16-02-2021 19:30");
		job.setEnddateNtime("16-02-2021 20:00");
		job.setProfitValue(100);
		job.setStatus("Not Started");
		
		String res=jobController.createJob(token, job);
		String str="Job created!!";
		assertEquals(str,res);
	}
	@Test
	 void modifyJob() throws ParseException{

		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		JobDetail job= new JobDetail();
		job.setStartdateNtime("16-02-2021 19:30");
		job.setEnddateNtime("16-02-2021 20:00");
		job.setProfitValue(100);
		job.setStatus("Not Started");
		
		String res=jobController.modifyJob(token, job);
		String str="Job Updated!!!";
		assertEquals(str,res);
	}
	
	@Test
	 void getJobbyId() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		JobDetail job=jobService.getJobById(token, 2);
		JobDetail job1= jobController.getJobbyId(token, 2);
		assertEquals(job,job1);
		
	}
	
	@Test
	 void abortJobSuccess() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);	
			String exp=jobController.abortJob(token, 1);
			String str="Job Aborted!!";
			assertEquals(exp,str);
		}
	@Test
	 void abortJobFailed() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(false);
		String exp=jobController.abortJob(token, 1);
		String str="Something Went Wrong!!";
		assertEquals(exp,str);
	}
	
	@Test
	 void completeJobSuccess() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		when(jobService.completeJob(1)).thenReturn(true);
		when(jobService.completeJob(2)).thenReturn(false);
		String exp=jobController.completeJob(token, 1);
		String ex =jobController.completeJob(token, 2);
		String str="Job Completed";
		assertEquals(exp,str);
	}
	
	@Test
	 void completeJobFailed() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(false);
		String exp=jobController.completeJob(token, 1);
		String str="Something Went Wrong!!";
		assertEquals(exp,str);
	}
	@Test
	 void calculateSalary() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		int sum=jobService.calculateSalary(2);
		int expected=jobController.calculateSalary(token, 2);	
		assertEquals(expected,sum);
	}
	
	@Test
	 void calculateSalaryifZero() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(false);
		int sum=jobService.calculateSalary(2);
		int expected=jobController.calculateSalary(token, 2);	
		assertEquals(expected,sum);
	}
	
	
	
}

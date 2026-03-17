package com.katha.jobsmoduleMicroservice.service.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.jobsmoduleMicroservice.feign.EmployeeClient;
import com.katha.jobsmoduleMicroservice.feign.UserClient;
import com.katha.jobsmoduleMicroservice.model.JobDetail;
import com.katha.jobsmoduleMicroservice.repositories.JobsmoduleDAO;
import com.katha.jobsmoduleMicroservice.service.JobmoduleService;
import com.katha.jobsmoduleMicroservice.service.impl.JobmoduleServiceImpl;


@SpringBootTest(classes= {JobmoduleServiceImplTest.class})
@RunWith(SpringRunner.class)
class JobmoduleServiceImplTest {
	
	
	@InjectMocks
	private JobmoduleServiceImpl jobService;
	
	
	@Mock
	private JobsmoduleDAO jobRepo;

	@Mock
	UserClient uclient;
	
	@Mock
    EmployeeClient empclient;
	
	@Mock
	private JobmoduleService jobService1;
	
	
	@Test
	void createJobSuccess() throws ParseException{
		
		JobDetail job= new JobDetail();
		job.setStartdateNtime("27-02-2023 19:30");
		job.setEnddateNtime("27-02-2023 21:00");
		job.setProfitValue(100);
		job.setStatus("Not Started");
		String token="token1";
		when(uclient.validate(token)).thenReturn(true);
		boolean res=jobService.createJob(token,job);
		assertEquals(true,res);
	}
	
	@Test
	void createJobFailed() throws ParseException{
		
		JobDetail job= new JobDetail();
		job.setStartdateNtime("27-02-2023 19:30");
		job.setEnddateNtime("27-02-2023 21:00");
		job.setProfitValue(100);
		job.setStatus("Not Started");
		String token="token1";
		when(uclient.validate(token)).thenReturn(false);
		boolean res=jobService.createJob(token,job);
		assertEquals(false,res);
	}
	
	@Test
	void modifyJob() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		JobDetail job= new JobDetail();
		job.setJobId(1);
		job.setStartdateNtime("27-02-2023 19:30");
		job.setEnddateNtime("27-02-2023 21:00");
		job.setProfitValue(100);
		job.setStatus("Not Started");
		java.util.Optional<JobDetail> jobOpt=java.util.Optional.of(job);
		when(jobRepo.findById(1)).thenReturn(jobOpt);
		jobService.modifyJob(token, job);
	}
	@Test
	void modifyJobFailed() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(false);
		JobDetail job= new JobDetail();
		job.setJobId(1);
		job.setStartdateNtime("27-02-2023 19:30");
		job.setEnddateNtime("27-02-2023 21:00");
		job.setProfitValue(100);
		job.setStatus("Not Started");
		java.util.Optional<JobDetail> jobOpt=java.util.Optional.of(job);
		when(jobRepo.findById(1)).thenReturn(jobOpt);
		jobService.modifyJob(token, job);
	}
	
	@Test
	 void getJobbyId() {
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		JobDetail job= new JobDetail();
		job.setJobId(1);
		job.setStartdateNtime("27-02-2023 19:30");
		job.setEnddateNtime("27-02-2023 21:00");
		job.setProfitValue(100);
		job.setStatus("Not Started");
		java.util.Optional<JobDetail> jobOpt=java.util.Optional.of(job);
		when(jobRepo.findById(1)).thenReturn(jobOpt);
		JobDetail job2=jobService.getJobById(token,1);
		assertEquals(job2,job);
		
		
	}
	@Test
	 void getJobbyIdFailed() {
		String token2="token2";
		when(uclient.validate("token2")).thenReturn(false);
		JobDetail job=jobService.getJobById(token2, 2);
		assertEquals(null,job);
		
	}
	@Test
	 void changeDate(){
		  String date="16-02-2023 19:01";
		  String exp="2023-02-16T19:01:00";
		  String result=jobService.changeDate(date);
		  assertEquals(exp,result);
		}
	
	@Test
	 void abortJob() {
		JobDetail job= new JobDetail();
		job.setJobId(1);
		job.setStartdateNtime("27-02-2023 19:30");
		job.setEnddateNtime("27-02-2023 21:00");
		job.setProfitValue(100);
		job.setStatus("Not Started");
		java.util.Optional<JobDetail> jobOpt=java.util.Optional.of(job);
		when(jobRepo.findById(1)).thenReturn(jobOpt);
		jobService.abortJob(1);
		assertTrue(true);
	}
	@Test
	void calculateSalary() {
		JobDetail job= new JobDetail();
		job.setJobId(1);
		job.setStartdateNtime("27-02-2023 19:30");
		job.setEnddateNtime("27-02-2023 21:00");
		job.setProfitValue(100);
		job.setStatus("Completed");
		 List<JobDetail> jobList=new ArrayList<>();
		 jobList.add(job);
		 when(jobRepo.getJobsbyId(1)).thenReturn(jobList);
		 int sum=jobService.calculateSalary(1);
		 assertEquals(100,sum);
	 }

	@Test
	void calculateSalaryReturnsZero() {
		 List<JobDetail> jobList=new ArrayList<>();
		 when(jobRepo.getJobsbyId(1)).thenReturn(jobList);
		 int sum=jobService.calculateSalary(1);
		 assertEquals(0,sum);
	 }

	@Test
	void completeJob() {
		JobDetail job= new JobDetail();
		job.setJobId(1);
		job.setStartdateNtime("27-02-2023 19:30");
		job.setEnddateNtime("27-02-2023 21:00");
		job.setProfitValue(100);
		job.setStatus("Not Started");
		java.util.Optional<JobDetail> jobOpt=java.util.Optional.of(job);
		when(jobRepo.findById(1)).thenReturn(jobOpt);
		jobService.completeJob(1);
		assertTrue(true);
	}
	
	  @Test
	   void getAllJobs() {
		  String token2="token2";
		  when(uclient.validate("token2")).thenReturn(true);
		  JobDetail job= new JobDetail();
			job.setJobId(1);
			job.setStartdateNtime("27-02-2023 19:30");
			job.setEnddateNtime("27-02-2023 21:00");
			job.setProfitValue(100);
			job.setStatus("Not Started");
			JobDetail job2= new JobDetail();
			job2.setJobId(2);
			job2.setStartdateNtime("27-02-2023 19:30");
			job2.setEnddateNtime("27-02-2023 21:00");
			job2.setProfitValue(100);
			job2.setStatus("Not Started");
			 List<JobDetail> jobList=new ArrayList<>();
			 jobList.add(job);
			 jobList.add(job2);
			 when(jobRepo.findAll()).thenReturn(jobList);
			 List<JobDetail> jobList2=jobService.getAllJobs(token2);
			 assertEquals(jobList,jobList2);	 
	}
	  @Test  // tests for get all jobs failed cause of token
	   void getAllJobsFailed() {
		  String token2="token2";
		  when(uclient.validate("token2")).thenReturn(false);
		  JobDetail job= new JobDetail();
			job.setJobId(1);
			job.setStartdateNtime("27-02-2023 19:30");
			job.setEnddateNtime("27-02-2023 21:00");
			job.setProfitValue(100);
			job.setStatus("Not Started");
			JobDetail job2= new JobDetail();
			job2.setJobId(2);
			job2.setStartdateNtime("27-02-2023 19:30");
			job2.setEnddateNtime("27-02-2023 21:00");
			job2.setProfitValue(100);
			job2.setStatus("Not Started");
			 List<JobDetail> jobList=new ArrayList<>();
			 jobList.add(job);
			 jobList.add(job2);
			 when(jobRepo.findAll()).thenReturn(jobList);
			 List<JobDetail> jobList2=jobService.getAllJobs(token2);
			 assertEquals(new ArrayList<>(),jobList2);
			 
	}
	  @Test
	void getAvailableJobs() {
		 String token2="token2";
		  when(uclient.validate("token2")).thenReturn(true);
		  JobDetail job= new JobDetail();
			job.setJobId(1);
			job.setStartdateNtime("27-02-2023 19:30");
			job.setEnddateNtime("27-02-2023 21:00");
			job.setProfitValue(100);
			job.setStatus("Not Started");
			JobDetail job2= new JobDetail();
			job2.setJobId(2);
			job2.setStartdateNtime("27-02-2023 19:30");
			job2.setEnddateNtime("27-02-2023 21:00");
			job2.setProfitValue(100);
			job2.setStatus("Completed");
			List<JobDetail> jobList=new ArrayList<>();
			jobList.add(job);
			jobList.add(job2);
			when(jobRepo.findAll()).thenReturn(jobList);
			List<JobDetail> jobList2=new ArrayList<>();
			jobList2.add(job);
			List<JobDetail> jobList3=jobService.getAvailableJobs(token2);
			assertEquals(jobList2,jobList3);
			
		}
	  @Test
		void getAvailableJobsFailed() {
			 String token2="token2";
			  when(uclient.validate("token2")).thenReturn(false);
				List<JobDetail> jobList=jobService.getAvailableJobs(token2);
				assertEquals(new ArrayList<>(),jobList);
				
			}
		


	
	

	
	
	
}

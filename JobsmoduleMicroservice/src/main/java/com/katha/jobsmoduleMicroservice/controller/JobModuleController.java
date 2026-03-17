package com.katha.jobsmoduleMicroservice.controller;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.katha.jobsmoduleMicroservice.feign.EmployeeClient;
import com.katha.jobsmoduleMicroservice.feign.UserClient;
import com.katha.jobsmoduleMicroservice.model.JobDetail;
import com.katha.jobsmoduleMicroservice.repositories.JobsmoduleDAO;
import com.katha.jobsmoduleMicroservice.service.impl.JobmoduleServiceImpl;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@CrossOrigin(origins ="http://localhost:4200",methods={RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE})
@RestController
public class JobModuleController {
	
	@Autowired
	UserClient uclient;
	
	@Autowired
	EmployeeClient empclient;
	
	@Autowired
	private JobmoduleServiceImpl jobService;
	
	@Autowired
	private JobsmoduleDAO jobRepo;
	
	
	@GetMapping("/Jobs")
	public List<JobDetail> getAllJobs(@RequestHeader(name="Authorization") String token1) {
			return jobService.getAllJobs(token1);
		}
	
	@GetMapping("/AvailableJobs")
	public List<JobDetail> getAvailableJobs(@RequestHeader(name="Authorization") String token1) {
			return jobService.getAvailableJobs(token1);
		}
	
	@GetMapping("/JobsById/{userId}")
	public List<JobDetail> getJobsbyId(@RequestHeader(name="Authorization") String token1, @PathVariable int userId) {
		if(uclient.validate(token1)) {	
		return jobRepo.getJobsbyId(userId);
		}
		return new ArrayList<>();
	}
		 
	@PostMapping("/createJob")
	public String createJob(@RequestHeader(name="Authorization") String token1,@Valid @RequestBody JobDetail job)throws ParseException {
		log.info("Creating....");
		jobService.createJob(token1,job) ;
		return "Job created!!";
	}

	@PutMapping("/modifyJob")
	public String modifyJob(@RequestHeader(name="Authorization") String token1, @Valid @RequestBody JobDetail job) {
		log.info("modifying....");
		jobService.modifyJob(token1,job);
		return "Job Updated!!!";
	}
	
	@GetMapping("/getJob/{jobId}")
	public JobDetail getJobbyId(@RequestHeader(name="Authorization") String token1,@PathVariable int jobId) {
		return jobService.getJobById(token1,jobId);
	}
	
	@GetMapping("/abortJob/{jobId}")
	public String abortJob(@RequestHeader(name="Authorization") String token1,@PathVariable int jobId) {
		if(uclient.validate(token1)) {	
			jobService.abortJob(jobId);
			return "Job Aborted!!";
		}
		
		return "Something Went Wrong!!";
	}
	
	@GetMapping("/completeJob/{jobId}")
	public String completeJob(@RequestHeader(name="Authorization") String token1,@PathVariable int jobId) {
		if(uclient.validate(token1)) {	
			boolean result=jobService.completeJob(jobId);
			if(result) {
				return "Job Completed";
			}
		}
		return "Something Went Wrong!!";
	}
	
	@GetMapping("/getSalary/{userId}")
	public int calculateSalary(@RequestHeader(name="Authorization") String token1,@PathVariable int userId) {
		
		if(uclient.validate(token1)) {	
			int sum=jobService.calculateSalary(userId);
			empclient.updateSalary(token1, userId, sum);
			return sum;
		}
	return 0;
	}
}
//o	GET: /Jobs (Output: all available Jobs details)
//o	POST: /createJob (Input: JobDetails | Output: Success message/ display list of updated list of jobs)
//o	POST: /modifyJob (Input: JobDetails | Output: Success message/ display list of updated list of jobs)
//o	POST: /processJobs(Input:JobDetails | Output: Redirect to Job processing page)

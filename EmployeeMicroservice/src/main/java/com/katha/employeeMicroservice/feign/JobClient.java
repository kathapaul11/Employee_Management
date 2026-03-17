package com.katha.employeeMicroservice.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.katha.employeeMicroservice.model.JobDetail;

import jakarta.validation.Valid;


@FeignClient(name="jobs-module-microservice")
public interface JobClient {

	@GetMapping("/getJob/{jobId}")
	public JobDetail getJobbyId(@RequestHeader(name="Authorization") String token1,@PathVariable int jobId);
	
	@PutMapping("/modifyJob")
	public String modifyJob(@RequestHeader(name="Authorization") String token1, @Valid @RequestBody JobDetail job);
	
	@GetMapping("/JobsById/{userId}")
	public List<JobDetail> getJobsbyId(@RequestHeader(name="Authorization") String token1, @PathVariable int userId);
}
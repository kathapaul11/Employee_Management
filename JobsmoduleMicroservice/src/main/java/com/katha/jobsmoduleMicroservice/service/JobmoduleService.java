
package com.katha.jobsmoduleMicroservice.service;

import java.text.ParseException;
import java.util.List;

import com.katha.jobsmoduleMicroservice.model.JobDetail;


public interface JobmoduleService {

	boolean createJob(String token,JobDetail job) throws ParseException;
	void modifyJob(String token,JobDetail job);
	List<JobDetail> getAllJobs(String token);
	
	
	
}

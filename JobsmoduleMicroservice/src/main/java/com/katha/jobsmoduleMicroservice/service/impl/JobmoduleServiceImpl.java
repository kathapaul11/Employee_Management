package com.katha.jobsmoduleMicroservice.service.impl;



import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.katha.jobsmoduleMicroservice.feign.UserClient;
import com.katha.jobsmoduleMicroservice.model.JobDetail;
import com.katha.jobsmoduleMicroservice.repositories.JobsmoduleDAO;
import com.katha.jobsmoduleMicroservice.service.JobmoduleService;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Service
public class JobmoduleServiceImpl implements JobmoduleService {
	
	@Autowired
	 UserClient uclient;
	
	@Autowired
	private JobsmoduleDAO jobRepo;

	private JobDetail job1=new JobDetail();
	
	@Override
	public boolean createJob(String token,JobDetail job) throws ParseException{
		
		if(uclient.validate(token)) {	
			jobRepo.save(job);
			return true;
		}
		
	return false;
		
	}

	@Override
	public void modifyJob(String token,JobDetail job) {
		if(uclient.validate(token)) {
			Optional<JobDetail> jobOpt= jobRepo.findById(job.getJobId());
			if(jobOpt.isPresent()) {
				job1=jobOpt.get();
			}
		job1.setProfitValue(job.getProfitValue());
		job1.setEnddateNtime(job.getEnddateNtime());
		job1.setStartdateNtime(job.getStartdateNtime());
		job1.setStatus(job.getStatus());
		if(job.getEmp_id()!=null) {
		job1.setEmp_id(job.getEmp_id());
		}
		jobRepo.save(job1);
		}
		
	}
	
	public JobDetail getJobById(String token,int id) {
		if(uclient.validate(token)) {
			Optional<JobDetail> jobOpt= jobRepo.findById(id);
			if(jobOpt.isPresent()) {
				job1=jobOpt.get();
			}
		return job1;
		}
		return null;
	}
	
	
	public void abortJob(int jobId) {
		Optional<JobDetail> jobOpt= jobRepo.findById(jobId);
		if(jobOpt.isPresent()) {
			job1=jobOpt.get();
		}
		job1.setStatus("Aborted");
		jobRepo.save(job1);
	}
	
	public boolean completeJob(int jobId) {
		Optional<JobDetail> jobOpt= jobRepo.findById(jobId);
		if(jobOpt.isPresent()) {
			job1=jobOpt.get();
		}
		String exp_time=changeDate(job1.getEnddateNtime());
		//16-02-2023 19:01
		SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
	    try {
			Date date = inputFormat.parse(exp_time);
			Date now=new Date();
			if(now.after(date)) {
				log.info(now+" is after "+date);
				job1.setStatus("Completed");
			    jobRepo.save(job1);
			    return true;
			}else {
				log.info(now+" is before "+date);
				return false;
			}
		} catch (ParseException e) {                                                                  
			e.printStackTrace();
		}
	    return false;
	}
	
	public String changeDate(String str){
		  String date=str.substring(0,2);
		  String month=str.substring(3,5);
		  String year=str.substring(6,10);
		  String hour=str.substring(11,13);
		  String minute=str.substring(14,16);
		  return year+"-"+month+"-"+date+"T"+hour+":"+minute+":00";
		  
		}
	
 public int calculateSalary(int userId) {
	 int sum=0;
	 List<JobDetail> joblist=jobRepo.getJobsbyId(userId);
		for(int i=0;i<joblist.size();i++) {
			if(joblist.get(i).getStatus().equals("Completed")) {
				sum= sum + joblist.get(i).getProfitValue();
			}
		}
		return sum;
 }
	

	@Override
	public List<JobDetail> getAllJobs(String token) {
		if(uclient.validate(token)) {
		return jobRepo.findAll();
		}
		return new ArrayList<>();
	}
	
	public List<JobDetail> getAvailableJobs(String token) {
		if(uclient.validate(token)) {
		List<JobDetail> joblist= jobRepo.findAll();
		List<JobDetail> newjoblist= new ArrayList<>();
		for(int j=0;j<joblist.size();j++) {
			if(joblist.get(j).getStatus().equals("Not Started")) {
				newjoblist.add(joblist.get(j));
			}
		}
		return newjoblist;
		}
		return new ArrayList<>();
	}


	
		

}

package com.katha.jobsmoduleMicroservice;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.katha.jobsmoduleMicroservice.model.JobDetail;
import com.katha.jobsmoduleMicroservice.repositories.JobsmoduleDAO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class ScheduledTasks {


	@Autowired
	private JobsmoduleDAO jobRepo;

	private List<JobDetail>joblist= new ArrayList<>();
	
	@Scheduled(fixedRate = 60*1000)
	public void checkAbortStatus() {
		joblist=jobRepo.getJobsbyStatus("Aborted");
		if(joblist!=null) {
			for(int i=0;i<joblist.size();i++) {
				joblist.get(i).setStatus("Not Started");
				joblist.get(i).setEmp_id(null);
				jobRepo.save(joblist.get(i));
			}
			log.info("------->");
			log.info("Task Completed! In Minute."+ new Date());
		}
	}
	
	@Scheduled(fixedRate = 24*60*60*1000)
	public void checkInProgressStatus() {
		joblist=jobRepo.getJobsbyStatus("In Progress");
		if(joblist!=null) {
			for(int i=0;i<joblist.size();i++) {
				joblist.get(i).setStatus("Not Started");
				joblist.get(i).setEmp_id(null);
				jobRepo.save(joblist.get(i));
			}
			log.info("------->");
			log.info("Task Completed! In A Day.");
		}
	}
}

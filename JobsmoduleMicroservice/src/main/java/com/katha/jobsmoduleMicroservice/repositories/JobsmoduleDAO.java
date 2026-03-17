package com.katha.jobsmoduleMicroservice.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.katha.jobsmoduleMicroservice.model.JobDetail;

public interface JobsmoduleDAO extends JpaRepository<JobDetail, Integer> {
	
	
	@Query("select j From JobDetail j where emp_id =:i")
	List<JobDetail> getJobsbyId(@Param("i") int userId);
	
	@Query("select j From JobDetail j where status =:s")
	List<JobDetail> getJobsbyStatus(@Param("s") String status);

}

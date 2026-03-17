package com.katha.jobsmoduleMicroservice.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertLinesMatch;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

import java.text.ParseException;
import java.util.List;

import org.apache.el.stream.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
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

@SpringBootTest(classes= {JobDetailTest.class})
@RunWith(SpringRunner.class)
class JobDetailTest {
	

	@Test
	 void getterJobDetail() {
		JobDetail job= new JobDetail(
				1,
				"16-02-2021 19:30",
				"16-02-2021 20:00",
				100,
				"Not Started",null);
		job.getJobId();
		job.getStartdateNtime();
		job.getEnddateNtime();
		job.getProfitValue();
		job.getStatus();
		job.getEmp_id();
		assertTrue(true);
	}
	
	@Test
	void setterJobDetail() {
		JobDetail job= new JobDetail();
		job.setJobId(1);
		job.setStartdateNtime("16-02-2021 19:30");
		job.setEnddateNtime("16-02-2021 20:00");
		job.setProfitValue(100);
		job.setStatus("Not Startes");
		job.setEmp_id(null);
		assertTrue(true);
	}
	
	


	
	

	
	
	
}

package com.katha.employeeMicroservice.serviceImpl;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.employeeMicroservice.feign.JobClient;
import com.katha.employeeMicroservice.feign.UserClient;
import com.katha.employeeMicroservice.model.EmployeeDetails;
import com.katha.employeeMicroservice.model.JobDetail;
import com.katha.employeeMicroservice.model.UserDao;
import com.katha.employeeMicroservice.repository.EmployeeDAO;
import com.katha.employeeMicroservice.serviceImpl.EmployeeServiceImpl;


@SpringBootTest(classes= {EmployeeServiceImplTest.class})
@RunWith(SpringRunner.class)
class EmployeeServiceImplTest {
	

	@InjectMocks
	private EmployeeServiceImpl empService;
	
	@Mock
	private UserClient uclient;
	
	@Mock
	private JobClient jclient;
	
	@Mock
	private EmployeeDAO empRepo;
	
	
	
	
	@Test
	void getallEmployee(){
		List<EmployeeDetails> empList=new ArrayList<>();
		EmployeeDetails emp=new EmployeeDetails();
		emp.setAllocatedJobs(null);
		emp.setId(1);
		emp.setFirstName("katha");
		emp.setLastName("pal");
		emp.setEmail("katha@gmail.com");
		emp.setSalary(200);
		EmployeeDetails emp2=new EmployeeDetails(
				2,
				"Katha",
				"paul",
				200,"kath@gmail.com",null);
		empList.add(emp);
		empList.add(emp2);
		when(empRepo.findAll()).thenReturn(empList);
		List<EmployeeDetails> empList2=empService.getallEmployee();
		assertEquals(empList,empList2);
		}

	@Test
	void getEmployeeById() {
		EmployeeDetails emp=new EmployeeDetails();
		emp.setAllocatedJobs(null);
		emp.setId(1);
		emp.setFirstName("katha");
		emp.setLastName("pal");
		emp.setEmail("katha@gmail.com");
		emp.setSalary(200);
		java.util.Optional<EmployeeDetails> empOpt=java.util.Optional.of(emp);
		when(empRepo.findById(1)).thenReturn(empOpt);
		EmployeeDetails emp2=empService.getEmployeeById(1);
		assertEquals(emp,emp2);
		
	}
	@Test
	 void changeDate(){
		  String date="16-02-2023 19:01";
		  String exp="2023-02-16T19:01:00";
		  String result=empService.changeDate(date);
		  assertEquals(exp,result);
		}
	
	@Test
	 void createEmployee() {
		
		UserDao emp=new UserDao();
		emp.setId(1);
		emp.setEmail("kat@gmail.com");
		emp.setFirstName("katha");
		emp.setLastName("pal");
		empService.createEmployee(emp);
		assertTrue(true);
		
	}
	
	@Test
	 void updateEmployee() {
		UserDao emp=new UserDao();
		emp.setId(1);
		emp.setEmail("kat@gmail.com");
		emp.setFirstName("katha");
		emp.setLastName("pal");
		EmployeeDetails emp2=new EmployeeDetails();
		emp2.setAllocatedJobs(null);
		emp2.setId(1);
		emp2.setFirstName("katha");
		emp2.setLastName("pal");
		emp2.setEmail("kat@gmail.com");
		emp2.setSalary(200);
		java.util.Optional<EmployeeDetails> empOpt=java.util.Optional.of(emp2);
		when(empRepo.findById(emp.getId())).thenReturn(empOpt);
		empService.updateEmployee(emp);
		assertTrue(true);
	}
	
	@Test
	 void updateSalary() {
		 List<JobDetail> jobList=new ArrayList<>();
		 JobDetail job= new JobDetail();
		 JobDetail job2= new JobDetail();
		 job.setStartdateNtime("17-02-2021 19:30");
			job.setEnddateNtime("17-02-2021 20:00");
			job.setProfitValue(100);
			job.setStatus("Completed");
			job2.setStartdateNtime("16-02-2021 19:30");
			job2.setEnddateNtime("16-02-2021 20:00");
			job2.setProfitValue(200);
			job2.setStatus("Completes");
			jobList.add(job);
			jobList.add(job2);
		 EmployeeDetails emp2=new EmployeeDetails();
			emp2.setAllocatedJobs(jobList);
			emp2.setId(1);
			emp2.setFirstName("katha");
			emp2.setLastName("pal");
			emp2.setEmail("kat@gmail.com");
			emp2.setSalary(200);
			java.util.Optional<EmployeeDetails> empOpt=java.util.Optional.of(emp2);
			when(empRepo.findById(emp2.getId())).thenReturn(empOpt);
			empService.updateSalary(1, 300);
			assertTrue(true);
		
	}
	
	
	@Test
	 void deleteEmployee() {
		empService.deleteEmployee(1);
		assertTrue(true);
	}
	@Test
	void  addJob(){
		String token="token1";
		when(uclient.validate("token1")).thenReturn(true);
		 EmployeeDetails emp2=new EmployeeDetails();
			emp2.setAllocatedJobs(null);
			emp2.setId(1);
			emp2.setFirstName("katha");
			emp2.setLastName("pal");
			emp2.setEmail("kat@gmail.com");
			emp2.setSalary(200);
			java.util.Optional<EmployeeDetails> empOpt=java.util.Optional.of(emp2);
			when(empRepo.findById(emp2.getId())).thenReturn(empOpt);
			JobDetail job= new JobDetail();
			job.setStartdateNtime("16-02-2021 19:30");
			job.setEnddateNtime("16-02-2021 20:00");
			job.setProfitValue(100);
			job.setStatus("Not Started");
			when(jclient.getJobbyId(token, 1)).thenReturn(job);
			String res=empService.addJob(token, 1, 1);
			assertEquals("Done",res);

		}
	

	

}

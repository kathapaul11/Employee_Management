package com.katha.employeeMicroservice.serviceImpl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.katha.employeeMicroservice.feign.JobClient;
import com.katha.employeeMicroservice.model.EmployeeDetails;
import com.katha.employeeMicroservice.model.JobDetail;
import com.katha.employeeMicroservice.model.UserDao;
import com.katha.employeeMicroservice.repository.EmployeeDAO;
import com.katha.employeeMicroservice.service.EmployeeService;



@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
	private EmployeeDAO empRepo;
	
	@Autowired
	private JobClient jclient;
	
	private EmployeeDetails emp= new EmployeeDetails();
	

	@Override
	public void createEmployee(UserDao user) {
		emp.setId(user.getId());
		emp.setFirstName(user.getFirstName());
		emp.setLastName(user.getLastName());
		emp.setEmail(user.getEmail());
		empRepo.save(emp);
		
	}
	public String addJob(String token1,int userId,int jobId){
	Optional<EmployeeDetails> employee= empRepo.findById(userId);
		if(employee.isPresent()) {
			emp=employee.get();
		}
		JobDetail job=jclient.getJobbyId(token1, jobId);  //Job that needs allocation
	    List<JobDetail> jobList= jclient.getJobsbyId(token1, userId);//already allocated joblist of employee
	    
		String exp_Start=changeDate(job.getStartdateNtime());
		SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		try {
			Date startdate = inputFormat.parse(exp_Start);
			Date now=new Date();
			
			if(jobList.isEmpty()) {
				if(startdate.before(now) ) {
					   return "Timeout";
					}else {
						job.setEmp_id(userId);
						job.setStatus("In Progress");
						jclient.modifyJob(token1, job);
						jobList.add(job);
						emp.setAllocatedJobs(jobList);
						return "Done";
					}
		        }
			for(int i=0;i<jobList.size();i++) {
				String exp_End1=changeDate(jobList.get(i).getEnddateNtime());
				Date enddate1 = inputFormat.parse(exp_End1);
				
				if(startdate.before(now) ) {
				   return "Timeout";
				}
				else if (startdate.before(enddate1)) {
					return "Other Jobs";
				}
			}

			job.setEmp_id(userId);
			job.setStatus("In Progress");
			jclient.modifyJob(token1, job);
			jobList.add(job);
			emp.setAllocatedJobs(jobList);
			return "Done";
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return "Other Jobs";
		

	}
	
	
	public String changeDate(String str){
		  String date=str.substring(0,2);
		  String month=str.substring(3,5);
		  String year=str.substring(6,10);
		  String hour=str.substring(11,13);
		  String minute=str.substring(14,16);
		  return year+"-"+month+"-"+date+"T"+hour+":"+minute+":00";
		   
		}
	

	@Override
	public void updateEmployee(UserDao user) {
	  Optional<EmployeeDetails> employee= empRepo.findById(user.getId());
	  if(employee.isPresent()) {
		emp=employee.get();
		}
	  	emp.setFirstName(user.getFirstName());
		emp.setLastName(user.getLastName());
		emp.setEmail(user.getEmail());
		empRepo.save(emp);
	}
	
	public void updateSalary(int userId,int salary) {
		Optional<EmployeeDetails> employee= empRepo.findById(userId);
		if(employee.isPresent()) {
			emp=employee.get();
		}
		emp.setSalary(salary);
		empRepo.save(emp);
		
	}

	@Override
	public void deleteEmployee(int id) {

		empRepo.deleteById(id);
	}

	@Override
	public List<EmployeeDetails> getallEmployee() {
	
		return empRepo.findAll();
	}
	
	public EmployeeDetails getEmployeeById(int empId) {
		Optional<EmployeeDetails> employee= empRepo.findById(empId);
		if(employee.isPresent()) {
			return employee.get();
		}
		return null;
	}

	



	

}

package com.katha.jobsmoduleMicroservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name="employee-microservice")
public interface EmployeeClient {
	
	@PutMapping("/updateSalary/{userId}/{salary}")
	public void updateSalary(@RequestHeader(name="Authorization") String token1,@PathVariable int userId,@PathVariable int salary);

}

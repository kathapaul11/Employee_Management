package com.katha.userDetailsMicroservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.katha.userDetailsMicroservice.model.UserDao;




@FeignClient(name="employee-microservice")
public interface EmployeeClient {
	@PostMapping("/CreateEmployee")
	public ResponseEntity<String> createEmployee(@RequestBody UserDao user) ;

	@PostMapping("/UpdateEmployee")
	public ResponseEntity<String> modifyEmployee(@RequestHeader(name="Authorization") String token1, @RequestBody UserDao user);

	@DeleteMapping("/DeleteEmployee/{id}")
	public ResponseEntity<String> deleteEmployee(@RequestHeader(name="Authorization") String token1,@PathVariable int id);
	
	

}

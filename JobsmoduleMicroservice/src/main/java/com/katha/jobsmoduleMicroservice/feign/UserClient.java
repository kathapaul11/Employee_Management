package com.katha.jobsmoduleMicroservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;


@FeignClient(name="users-details-microservice")
public interface UserClient {
	
	@GetMapping("/validate")
	public boolean validate( @RequestHeader(name="Authorization")String token1);
}

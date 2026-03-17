package com.katha.employeeMicroservice.model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.katha.employeeMicroservice.feign.UserClient;
import com.katha.employeeMicroservice.model.EmployeeDetails;
import com.katha.employeeMicroservice.model.UserDao;
import com.katha.employeeMicroservice.repository.EmployeeDAO;
import com.katha.employeeMicroservice.serviceImpl.EmployeeServiceImpl;

import jakarta.validation.Valid;

@SpringBootTest(classes= {UserDaoTest.class})
@RunWith(SpringRunner.class)
class UserDaoTest {
	

	@InjectMocks
	private EmployeeServiceImpl service;
	
	@Mock
	private UserClient uclient;
	
	@Mock
	private EmployeeDAO empRepo;
	
	@Test
	 void userDaogettertest() {
		
		UserDao userdao=new UserDao();
		
		userdao.setId(2);
		userdao.setFirstName("hijkghg");
		userdao.setLastName("okgjghhg");
		userdao.setEmail("katha@gmail.com");
		
		UserDao userdao1=new UserDao(3,"KJIHHH","IJIJKLJ","kat@gmail.com");
		userdao1.getId();
		userdao1.getFirstName();
		userdao1.getLastName();
		userdao1.getEmail();
		
		int id=userdao.getId();
		
		assertEquals(2,id);


	}
	

}

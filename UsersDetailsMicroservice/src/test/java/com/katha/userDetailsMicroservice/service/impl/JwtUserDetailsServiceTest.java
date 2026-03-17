package com.katha.userDetailsMicroservice.service.impl;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.userDetailsMicroservice.model.UserCredentials;
import com.katha.userDetailsMicroservice.service.impl.JwtUserDetailsService;
import com.katha.userDetailsMicroservice.service.impl.UserServiceImpl;



@SpringBootTest(classes= {JwtUserDetailsServiceTest.class})
@RunWith(SpringRunner.class)
 class JwtUserDetailsServiceTest {

	@InjectMocks
	private JwtUserDetailsService jwtService;
	

	@Mock
	private UserServiceImpl service;
	

	@Test
	 void loadUserByUsername() throws UsernameNotFoundException {
		
		UserDetails user= new org.springframework.security.core.userdetails.User("abha11@gmail.com","Lk1hjghyty34",new ArrayList<>());
		UserCredentials uc=new UserCredentials();	
		uc.setUsername("abha11@gmail.com");
		uc.setPassword("Lk1hjghyty34");
		when(service.getuser("abha11@gmail.com")).thenReturn(uc);
		UserDetails user2= jwtService.loadUserByUsername("abha11@gmail.com");
		assertEquals(user,user2);
	}
	
}

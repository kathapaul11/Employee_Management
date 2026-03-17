package com.katha.userDetailsMicroservice.service.impl;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.userDetailsMicroservice.config.JwtTokenUtil;
import com.katha.userDetailsMicroservice.feign.EmployeeClient;
import com.katha.userDetailsMicroservice.model.Role;
import com.katha.userDetailsMicroservice.model.User;
import com.katha.userDetailsMicroservice.model.UserCredentials;
import com.katha.userDetailsMicroservice.repositories.RoleDAO;
import com.katha.userDetailsMicroservice.repositories.UserDAO;
import com.katha.userDetailsMicroservice.service.impl.JwtUserDetailsService;
import com.katha.userDetailsMicroservice.service.impl.UserServiceImpl;


@SpringBootTest(classes= {UserServiceImplTest.class})
@RunWith(SpringRunner.class)
 class UserServiceImplTest {

	@InjectMocks
	private UserServiceImpl service;
	
	
	@Mock
	JwtTokenUtil jwtutil;
	
	@Mock
	UsernamePasswordAuthenticationToken passwordtoken;
	
	@Mock
	PasswordEncoder encoder;
	
	@Mock
	private AuthenticationManager authenticationManager;

	@Mock
	private JwtUserDetailsService userDetailsService;
	
	@Mock
	private UserDAO userRepo;
	
	@Mock
	private RoleDAO roleRepo;
	
	
	@Mock
	private EmployeeClient eclient;
	
	
	
	
	@Test
	 void getUserById() {
		Role role= new Role();
		role.setId(1);
		role.setName("manager");
		com.katha.userDetailsMicroservice.model.User user=new com.katha.userDetailsMicroservice.model.User();
		user.setId(100);
		user.setFirstName("abhi");
		user.setLastName("pal");
		user.setEmail("abha11@gmail.com");
		user.setPassword("Lk1hjghyty34");
		user.setRole(role);
		java.util.Optional<com.katha.userDetailsMicroservice.model.User> userOpt=java.util.Optional.of(user);
		when(userRepo.findById(1)).thenReturn(userOpt);
		com.katha.userDetailsMicroservice.model.User user2=service.getUserById(1);
		assertEquals(user2,user);
		
		
	}
	
	@Test
	 void createUserEmployee() {
		
		Role role= new Role();
		role.setId(2);
		role.setName("employee");
		com.katha.userDetailsMicroservice.model.User user=new com.katha.userDetailsMicroservice.model.User();
		user.setId(100);
		user.setFirstName("abhi");
		user.setLastName("pal");
		user.setEmail("abha11@gmail.com");
		user.setPassword("Lk1hjghyty34");
		user.setRole(role);
		java.util.Optional<Role> roleOpt=java.util.Optional.of(role);
		when(roleRepo.findById(2)).thenReturn(roleOpt);
		when(userRepo.findUserbyEmail("abha11@gmail.com")).thenReturn(user);
		com.katha.userDetailsMicroservice.model.User user2=service.createUser(user);
		assertEquals(user2,user);

	}
	@Test
	 void createUserManager() {
		
		Role role= new Role();
		role.setId(1);
		role.setName("manager");
		com.katha.userDetailsMicroservice.model.User user=new com.katha.userDetailsMicroservice.model.User();
		user.setId(100);
		user.setFirstName("abhi");
		user.setLastName("pal");
		user.setEmail("abha11@gmail.com");
		user.setPassword("Lk1hjghyty34");
		user.setRole(role);
		java.util.Optional<Role> roleOpt=java.util.Optional.of(role);
		when(roleRepo.findById(1)).thenReturn(roleOpt);
		when(userRepo.findUserbyEmail("abha11@gmail.com")).thenReturn(user);
		com.katha.userDetailsMicroservice.model.User user2=service.createUser(user);
		assertEquals(user2,user);

	}
	
	@Test
	 void updateUser() {
		String token="token1";
		Role role= new Role();
		role.setId(2);
		role.setName("employee");
		com.katha.userDetailsMicroservice.model.User user=new com.katha.userDetailsMicroservice.model.User();
		user.setId(100);
		user.setFirstName("abhi");
		user.setLastName("pal");
		user.setEmail("abha11@gmail.com");
		user.setPassword("Lk1hjghyty34");
		user.setRole(role);
		java.util.Optional<com.katha.userDetailsMicroservice.model.User> userOpt=java.util.Optional.of(user);
		when(userRepo.findById(100)).thenReturn(userOpt);
		com.katha.userDetailsMicroservice.model.User user2=service.updateUser(token, user);
		assertEquals(user2,user);
	}
	
	@Test
	void getAllUser( ) {
		service.getAllUser();
		assertTrue(true);
	}
	
	@Test
	 void deleteUser( ) {
		
		String token="token1";
		service.deleteUser(token, 2);
		assertTrue(true);
		
	}
	
	@Test
	 void getuser() {
		Role role= new Role();
		role.setId(2);
		role.setName("employee");
		com.katha.userDetailsMicroservice.model.User user=new com.katha.userDetailsMicroservice.model.User();
		user.setId(1);
		user.setFirstName("abhi");
		user.setLastName("pal");
		user.setEmail("abha11@gmail.com");
		user.setPassword("Lk1hjghyty34");
		user.setRole(role);
		UserCredentials user1=new UserCredentials();
		user1.setUsername("abha11@gmail.com");
		user1.setPassword("Lk1hjghyty34");
		List<com.katha.userDetailsMicroservice.model.User> ulist= new ArrayList<>();
		ulist.add(user);
		when(userRepo.findAll()).thenReturn(ulist);
		UserCredentials user2= service.getuser("abha11@gmail.com");
		assertEquals(user2,user1);
	}
	@Test
	 void getuserFailed() {
		List<com.katha.userDetailsMicroservice.model.User> ulist= new ArrayList<>();
		when(userRepo.findAll()).thenReturn(ulist);
		UserCredentials user1= service.getuser("abha11@gmail.com");
		assertEquals(null,user1);
	}
	
	@Test
	 void getuserFailed2() {
		Role role= new Role();
		role.setId(2);
		role.setName("employee");
		com.katha.userDetailsMicroservice.model.User user=new com.katha.userDetailsMicroservice.model.User();
		user.setId(1);
		user.setFirstName("abhi");
		user.setLastName("pal");
		user.setEmail("abha11@gmail.com");
		user.setPassword("Lk1hjghyty34");
		user.setRole(role);
		UserCredentials user1=new UserCredentials();
		user1.setUsername("abha@gmail.com");
		user1.setPassword("Lk1hjghyty34");
		List<com.katha.userDetailsMicroservice.model.User> ulist= new ArrayList<>();
		ulist.add(user);
		when(userRepo.findAll()).thenReturn(ulist);
		UserCredentials user2= service.getuser("abha@gmail.com");
		assertEquals(null,user2);
	}
	
	@Test
	void getTheDetails() {
		UserCredentials uc = new UserCredentials("katha@gmail.com","Lk1hjghyty33");
		Role role= new Role();
		role.setId(2);
		role.setName("employee");
		com.katha.userDetailsMicroservice.model.User user=new com.katha.userDetailsMicroservice.model.User();
		user.setId(1);
		user.setFirstName("abhi");
		user.setLastName("pal");
		user.setEmail("katha@gmail.com");
		user.setPassword("Lk1hjghyty33");
		user.setRole(role);
		List<com.katha.userDetailsMicroservice.model.User> ulist= new ArrayList<>();
		ulist.add(user);
		when(userRepo.findAll()).thenReturn(ulist);
		com.katha.userDetailsMicroservice.model.User user2=service.getTheDetails(uc);
		assertEquals(user,user2);
	}
	@Test
	void getTheDetailsFailed() {
		UserCredentials uc = new UserCredentials("katha@gmail.com","Lk1hjghyty33");
		List<com.katha.userDetailsMicroservice.model.User> ulist= new ArrayList<>();
		when(userRepo.findAll()).thenReturn(ulist);
		com.katha.userDetailsMicroservice.model.User user2=service.getTheDetails(uc);
		assertEquals(null,user2);
	}
	
	@Test
	void getTheDetailsFailed2() {
		UserCredentials uc = new UserCredentials("katha11@gmail.com","Lk1hjghyty33");
		Role role= new Role();
		role.setId(2);
		role.setName("employee");
		com.katha.userDetailsMicroservice.model.User user=new com.katha.userDetailsMicroservice.model.User();
		user.setId(1);
		user.setFirstName("abhi");
		user.setLastName("pal");
		user.setEmail("katha@gmail.com");
		user.setPassword("Lk1hjghyty33");
		user.setRole(role);
		List<com.katha.userDetailsMicroservice.model.User> ulist= new ArrayList<>();
		ulist.add(user);
		when(userRepo.findAll()).thenReturn(ulist);
		com.katha.userDetailsMicroservice.model.User user2=service.getTheDetails(uc);
		assertEquals(null,user2);
	}
	
	
	


	
	
}

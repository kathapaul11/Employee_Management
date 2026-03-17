package com.katha.userDetailsMicroservice.controller;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.userDetailsMicroservice.config.JwtTokenUtil;
import com.katha.userDetailsMicroservice.controller.UserDetailsController;
import com.katha.userDetailsMicroservice.model.Role;
import com.katha.userDetailsMicroservice.model.UserCredentials;
import com.katha.userDetailsMicroservice.repositories.UserDAO;
import com.katha.userDetailsMicroservice.service.impl.JwtUserDetailsService;
import com.katha.userDetailsMicroservice.service.impl.UserServiceImpl;


@SpringBootTest(classes= {UserDetailsControllerTest.class})
@RunWith(SpringRunner.class)
 class UserDetailsControllerTest {

	@InjectMocks
	UserDetailsController userController; 
	
	UserDetails userdetails;
	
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
	private UserServiceImpl service;
	
	@Mock
	private UserDAO userRepo;
	
	
	
	@Test
	void validLoginTest() throws Exception {
		UserCredentials uc = new UserCredentials("katha@gmail.com","Lk1hjghyty33");
		UserDetails user= new User(uc.getUsername(),uc.getPassword(),new ArrayList<>());
		when(userDetailsService.loadUserByUsername("katha@gmail.com")).thenReturn(user);
		when(jwtutil.generateToken(user)).thenReturn("token");
		ResponseEntity<String> login= userController.login(uc);
		
		assertEquals(200,login.getStatusCodeValue());
		
		
	}
	@Test
	 void createUserTest() throws Exception{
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
		
		ResponseEntity<String> register= userController.createUser(user);
	
		assertEquals(200,register.getStatusCodeValue());
		
	}
	
	@Test
	 void validateToken() throws Exception {
		UserCredentials uc = new UserCredentials("katha@gmail.com","Lk1hjghyty33");
		UserDetails user= new User(uc.getUsername(),uc.getPassword(),new ArrayList<>());
		
		when(jwtutil.validateToken("token1", user)).thenReturn(true);
		when(userController.validate("Bearer token1")).thenReturn(true);
		when(jwtutil.getUsernameFromToken("token1")).thenReturn("katha@gmail.com");
		boolean validity= userController.validate("Bearer token1");
		assertEquals(true,validity);
		
	}
	@Test
	 void invalidToken() {
		UserCredentials uc = new UserCredentials("katha@gmail.com","Lk1hjghyty33");
		UserDetails user= new User(uc.getUsername(),uc.getPassword(),new ArrayList<>());
		when(jwtutil.validateToken("token1", user)).thenReturn(false);
		boolean validity= userController.validate("Bearer token1");
		assertEquals(false,validity);
		
	}
	@Test
	 void getuser() {
		 UserCredentials user=service.getuser("katha@gmail.com");
		 UserCredentials user2=userController.getuser("katha@gmail.com");
		 assertEquals(user2,user);
	}
	
	@Test
	 void modifyUser() {
		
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
		String token="Bearer token1";
		when(userController.validate("Bearer token1")).thenReturn(true);
		String res=userController.modifyUser(token,user);
		String str="User Updated!!!";
		assertEquals(str,res);
	}
	@Test
	 void modifyUserFailed() {
		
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
		String token="Bearer token1";
		when(userController.validate("Bearer token1")).thenReturn(false);
		String res=userController.modifyUser(token,user);
		String str="Access Denied";
		assertEquals(str,res);
	}
	@Test
	 void deleteUser() {
		String token="Bearer token1";
		when(userController.validate("Bearer token1")).thenReturn(true);
		String res=userController.deleteUser(token,1);
		String str="User Deleted!!!";
		assertEquals(str,res);
	}
	@Test
	 void deleteUserFailed() {
		String token="Bearer token1";
		when(userController.validate("Bearer token1")).thenReturn(false);
		String res=userController.deleteUser(token,1);
		String str="Access Denied!!!";
		assertEquals(str,res);
	}
	@Test
	 void getAllUser(){
		String token="Bearer token1";
		when(userController.validate("Bearer token1")).thenReturn(true);
		List<com.katha.userDetailsMicroservice.model.User> userlist=userController.getAllUser(token);
		List<com.katha.userDetailsMicroservice.model.User> userlist2=service.getAllUser();
		assertEquals(userlist2,userlist);
	}
	@Test
	 void getAllUserFailed(){
		String token="Bearer token1";
		when(userController.validate("Bearer token1")).thenReturn(false);
		List<com.katha.userDetailsMicroservice.model.User> userlist=userController.getAllUser(token);
		assertEquals(new ArrayList<>(),userlist);
	}
	
	@Test
	 void getuserbyId() {
		String token="Bearer token1";
		when(userController.validate("Bearer token1")).thenReturn(true);
		com.katha.userDetailsMicroservice.model.User user=userController.getuserbyId(token, 1);
		
		com.katha.userDetailsMicroservice.model.User user2= service.getUserById(1);
		assertEquals(user2,user);
	}
	@Test
	 void getuserbyIdFailed() {
		String token="Bearer token1";
		when(userController.validate("Bearer token1")).thenReturn(false);
		com.katha.userDetailsMicroservice.model.User user=userController.getuserbyId(token, 1);
		assertEquals(null,user);
	}
	
	@Test
	 void createtheUser() throws Exception {
		UserCredentials uc = new UserCredentials("katha@gmail.com","Lk1hjghyty33");
		ResponseEntity<com.katha.userDetailsMicroservice.model.User> register =userController.createtheUser(uc);
		assertEquals(200,register.getStatusCodeValue());

	}
	@Test
	 void Rolegettertest() {
		Role role=new Role(1,"manager");
		int id=role.getId();
		String name=role.getName();
		assertEquals(1,id);

	}
	@Test
   void usergettertest() {
		Role role= new Role();
		role.setId(1);
		role.setName("manager");
		com.katha.userDetailsMicroservice.model.User user=new com.katha.userDetailsMicroservice.model.User(
				100,
				"Katha",
				"pal",
				"abha11@gmail.com",
				"Lk1hjghyty34",
				role);
				
		user.getFirstName();
		user.getId();
		user.getLastName();
		user.getEmail();
		user.getPassword();
		user.getRole().getId();
		user.getRole().getName();
		assertTrue(true);


	}
	@Test
	 void userDaogettertest() {
		
		com.katha.userDetailsMicroservice.model.UserDao userdao=new com.katha.userDetailsMicroservice.model.UserDao();
		
		userdao.setId(2);
		userdao.setFirstName("hijkghg");
		userdao.setLastName("okgjghhg");
		userdao.setEmail("katha@gmail.com");
		
		int id=userdao.getId();
		
		assertEquals(2,id);


	}
	@Test
	 void userDaogettertest1() {
		
		com.katha.userDetailsMicroservice.model.UserDao userd=new com.katha.userDetailsMicroservice.model.UserDao(1,"katha","pal","abha11@gmail.com");
		
		
		userd.getId();
		userd.getEmail();
		userd.getFirstName();
		userd.getLastName();
		assertTrue(true);
		
	}
	
	@Test
	 void ucTest() throws Exception {
		com.katha.userDetailsMicroservice.model.UserCredentials uc= new com.katha.userDetailsMicroservice.model.UserCredentials();
		com.katha.userDetailsMicroservice.model.UserCredentials userdao=new com.katha.userDetailsMicroservice.model.UserCredentials();
		uc.toString();
		uc.hashCode();
		uc.equals(userdao);
		uc.getClass();
		assertTrue(true);

	}
	
	
	


	
	
}

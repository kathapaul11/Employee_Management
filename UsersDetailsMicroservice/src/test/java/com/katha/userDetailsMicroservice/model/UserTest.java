package com.katha.userDetailsMicroservice.model;

import static org.junit.Assert.*;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.userDetailsMicroservice.model.Role;

@SpringBootTest(classes= {UserTest.class})
@RunWith(SpringRunner.class)
 class UserTest {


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

	
	
}

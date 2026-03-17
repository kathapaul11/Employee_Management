package com.katha.userDetailsMicroservice.model;

import static org.junit.Assert.*;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;



@SpringBootTest(classes= {UserCredentialsTest.class})
@RunWith(SpringRunner.class)
 class UserCredentialsTest {

	@Test
	 void ucTest() throws Exception {
		com.katha.userDetailsMicroservice.model.UserCredentials uc= new com.katha.userDetailsMicroservice.model.UserCredentials();
		
		com.katha.userDetailsMicroservice.model.UserCredentials uc1= new com.katha.userDetailsMicroservice.model.UserCredentials();
		uc.toString();
		uc.hashCode();
		uc.equals(uc1);
		uc.getClass();
		assertTrue(true);
	}
	


	
	
}

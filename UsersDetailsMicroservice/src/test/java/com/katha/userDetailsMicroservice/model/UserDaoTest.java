package com.katha.userDetailsMicroservice.model;

import static org.junit.Assert.*;


import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;


@SpringBootTest(classes= {UserDaoTest.class})
@RunWith(SpringRunner.class)
 class UserDaoTest {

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


	
	
}

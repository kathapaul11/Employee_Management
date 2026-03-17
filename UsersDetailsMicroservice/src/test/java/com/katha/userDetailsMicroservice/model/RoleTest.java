package com.katha.userDetailsMicroservice.model;

import static org.junit.Assert.*;


import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.userDetailsMicroservice.model.Role;


@SpringBootTest(classes= {RoleTest.class})
@RunWith(SpringRunner.class)
class RoleTest {

	
	
	@Test
	 void Rolegettertest() {
		Role role=new Role(1,"manager");
		int id=role.getId();
		role.getName();
		assertEquals(1,id);

	}
	


	
	
}

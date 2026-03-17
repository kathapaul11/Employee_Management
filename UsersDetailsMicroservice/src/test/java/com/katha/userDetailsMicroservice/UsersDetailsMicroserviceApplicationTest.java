package com.katha.userDetailsMicroservice;

import static org.junit.Assert.*;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.userDetailsMicroservice.UsersDetailsMicroserviceApplication;


@SpringBootTest(classes= {UsersDetailsMicroserviceApplicationTest.class})
@RunWith(SpringRunner.class)
 class UsersDetailsMicroserviceApplicationTest {

	@Test
	void contextLoads() {
		UsersDetailsMicroserviceApplication.main(new String[] {});
	    assertTrue(true);
	}
}

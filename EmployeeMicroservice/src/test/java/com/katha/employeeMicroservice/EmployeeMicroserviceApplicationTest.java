package com.katha.employeeMicroservice;

import static org.junit.Assert.*;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.employeeMicroservice.EmployeeMicroserviceApplication;


@SpringBootTest(classes= {EmployeeMicroserviceApplicationTest.class})
@RunWith(SpringRunner.class)
class EmployeeMicroserviceApplicationTest {

	@Test
	 void contextLoads() {
		EmployeeMicroserviceApplication.main(new String[] {});
	    assertTrue(true);
	}
}

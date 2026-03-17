package com.katha.jobsmoduleMicroservice;


import static org.junit.Assert.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.jobsmoduleMicroservice.JobsmoduleMicroserviceApplication;

@SpringBootTest(classes= {JobsmoduleMicroserviceApplicationTest.class})
@RunWith(SpringRunner.class)
class JobsmoduleMicroserviceApplicationTest {
	
	@Test
		 void contextLoads() {
		    JobsmoduleMicroserviceApplication.main(new String[] {});
		    assertTrue(true);
		}
	
	
}

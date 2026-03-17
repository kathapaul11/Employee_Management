package com.katha.userDetailsMicroservice.service.impl;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.katha.userDetailsMicroservice.model.Role;
import com.katha.userDetailsMicroservice.repositories.RoleDAO;
import com.katha.userDetailsMicroservice.service.impl.RoleServiceImpl;


@SpringBootTest(classes= {RoleServiceImplTest.class})
@RunWith(SpringRunner.class)
 class RoleServiceImplTest {

	@InjectMocks
	private RoleServiceImpl roleService;
	
	
	@Mock
	private RoleDAO roleRepo;
	
	

	@Test
	void getRolewithId() {
		Role role= new Role(1,"manager");
		when(roleRepo.getReferenceById(1)).thenReturn(role);
		Role role2=roleService.getRolewithId(1);
		assertEquals(role2,role);
	}
	
}

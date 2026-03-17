package com.katha.userDetailsMicroservice.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.katha.userDetailsMicroservice.model.Role;
import com.katha.userDetailsMicroservice.repositories.RoleDAO;
import com.katha.userDetailsMicroservice.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {
	@Autowired
	private RoleDAO repo;

	@Override
	public Role getRolewithId(int id) {

		return repo.getReferenceById(id);
	}

}

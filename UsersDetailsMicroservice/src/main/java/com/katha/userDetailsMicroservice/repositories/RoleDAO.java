package com.katha.userDetailsMicroservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.katha.userDetailsMicroservice.model.Role;
@Repository
public interface RoleDAO extends JpaRepository<Role, Integer> {
	


}

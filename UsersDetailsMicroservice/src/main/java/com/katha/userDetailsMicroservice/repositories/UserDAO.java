package com.katha.userDetailsMicroservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.katha.userDetailsMicroservice.model.User;

@Repository
public interface UserDAO extends JpaRepository<User, Integer> {
	
	@Query("select u From User u where email =:e")
	User findUserbyEmail(@Param("e") String email);

}

 package com.katha.userDetailsMicroservice.service;


import com.katha.userDetailsMicroservice.model.User;


public interface UserService {

	public User createUser(User user);

	public User updateUser(String token,User user_update);

	public void deleteUser(String token,int userId);
	
	


}

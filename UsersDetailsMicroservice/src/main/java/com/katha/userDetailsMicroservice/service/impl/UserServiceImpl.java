package com.katha.userDetailsMicroservice.service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.katha.userDetailsMicroservice.feign.EmployeeClient;
import com.katha.userDetailsMicroservice.model.Role;
import com.katha.userDetailsMicroservice.model.User;
import com.katha.userDetailsMicroservice.model.UserCredentials;
import com.katha.userDetailsMicroservice.model.UserDao;
import com.katha.userDetailsMicroservice.repositories.RoleDAO;
import com.katha.userDetailsMicroservice.repositories.UserDAO;
import com.katha.userDetailsMicroservice.service.UserService;


@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserDAO userRepo;
	@Autowired
	private RoleDAO roleRepo;
	@Autowired
	private EmployeeClient eclient;
	
	
	private UserDao user1= new UserDao();
	
	private User user= new User();
	private Role role= new Role();
	

	@Override
	public User createUser(User user) {
		if(user.getRole().getName().equals("employee")) {
			Optional<Role> roleOpt= roleRepo.findById(2);
			if(roleOpt.isPresent()) {
				role=roleOpt.get();
			}
			user.setRole(role);
		}else {
			Optional<Role> roleOpt= roleRepo.findById(1);
			if(roleOpt.isPresent()) {
				role=roleOpt.get();
			}
			user.setRole(role);
		}
		userRepo.save(user);
		
		//Employee creation
		User usera=userRepo.findUserbyEmail(user.getEmail());
		user1.setId(usera.getId());
		user1.setFirstName(user.getFirstName());
		user1.setLastName(user.getLastName());
		user1.setEmail(user.getEmail());
		eclient.createEmployee(user1);
		return user;
	}

	@Override
	public User updateUser(String token,User userUpdate) {
		Optional<User> userOpt= userRepo.findById(userUpdate.getId());
		if(userOpt.isPresent()) {
			user=userOpt.get();
		}
		user.setFirstName(userUpdate.getFirstName());
		user.setLastName(userUpdate.getLastName());
		user.setEmail(userUpdate.getEmail());
		user.setPassword(userUpdate.getPassword());
		user.setRole(userUpdate.getRole());
		userRepo.save(user);
		
		//Employee Update
		
		user1.setId(userUpdate.getId());
		user1.setFirstName(userUpdate.getFirstName());
		user1.setLastName(userUpdate.getLastName());
		user1.setEmail(userUpdate.getEmail());
		eclient.modifyEmployee(token, user1);
		return user;
	}

	@Override
	public void deleteUser( String token,int userId) {
		//employee delete
		eclient.deleteEmployee(token, userId);
		userRepo.deleteById(userId);
		
	}
	
	public User getUserById(int id) {
		Optional<User> userOpt= userRepo.findById(id);
		if(userOpt.isPresent()) {
			user=userOpt.get();
		}
		return user;
	}
	
	public List<User> getAllUser( ) {
		
		return userRepo.findAll();	
	}
	
	
	public UserCredentials getuser(String username) {
		List<User> ulist = userRepo.findAll();
		for(int i=0;i<ulist.size();i++){
			
			user=ulist.get(i);
		
			if(user.getEmail().equals(username)) {
				UserCredentials us= new UserCredentials();
				us.setUsername(user.getEmail());
				us.setPassword(user.getPassword());
			return us;
			}
		}
		return null;
	}
	
	public User getTheDetails(UserCredentials uc) {
		List<User> ulist = userRepo.findAll();
		for(int i=0;i<ulist.size();i++){
			user=ulist.get(i);
		
			if(user.getEmail().equals(uc.getUsername())) {
				return user;
			}	
		}
		return null;
	}

}

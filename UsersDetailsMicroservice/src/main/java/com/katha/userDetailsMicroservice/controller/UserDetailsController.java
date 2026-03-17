package com.katha.userDetailsMicroservice.controller;



import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.katha.userDetailsMicroservice.config.JwtTokenUtil;
import com.katha.userDetailsMicroservice.model.User;
import com.katha.userDetailsMicroservice.model.UserCredentials;
import com.katha.userDetailsMicroservice.service.impl.JwtUserDetailsService;
import com.katha.userDetailsMicroservice.service.impl.UserServiceImpl;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@CrossOrigin(origins ="http://localhost:4200",methods= {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE})
public class UserDetailsController {
	
	
	
	@Autowired
	private UserServiceImpl service;
	
	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	@Autowired
	private PasswordEncoder encoder;

	@Autowired
	private JwtUserDetailsService userDetailsService;
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@Valid @RequestBody UserCredentials user)throws  DisabledException, BadCredentialsException{
		
		authenticate(user.getUsername(), user.getPassword());
		
		
		final UserDetails userDetails = userDetailsService
				.loadUserByUsername(user.getUsername());
		
		final String token = jwtTokenUtil.generateToken(userDetails);
		
		
		return new ResponseEntity<>(token,HttpStatus.OK);
		
	}
	
	
	@PostMapping(value = "/RegisterUser")
	public ResponseEntity<String> createUser(@Valid @RequestBody User user) {
		user.setPassword(encoder.encode(user.getPassword()));
		try {
		service.createUser(user);
		}
		catch(Exception e) {
			return  new ResponseEntity<>("Email Error",HttpStatus.BAD_REQUEST);
		}
		
		return  new ResponseEntity<>("User Created!!!",HttpStatus.OK);
	}
	
	
	private void authenticate(String username, String password) throws DisabledException,BadCredentialsException {
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
		} catch (DisabledException e) {
			throw new DisabledException("USER_DISABLED", e);
		} catch (BadCredentialsException e) {
			throw new BadCredentialsException("INVALID_CREDENTIALS", e);
		}
	}

	@GetMapping("/validate")
	public boolean validate( @RequestHeader(name="Authorization")String token1){
		String token=token1.substring(7);
		try {
			UserDetails user=userDetailsService.loadUserByUsername(jwtTokenUtil.getUsernameFromToken(token));
			if(jwtTokenUtil.validateToken(token, user)) {
				log.info("Validating...");
				return true;
			}else {
				return false;
			}
		}	
			catch(Exception e) {
		return false;
		}
	}
	

	@PostMapping ("/getUser/{id}")
	public UserCredentials getuser(String username) {
		return service.getuser(username);
	}

	@PutMapping("/UpdateUser")
	public String modifyUser(@RequestHeader(name="Authorization") String token1,@Valid @RequestBody User user) {
		if(validate(token1)) {
		service.updateUser(token1,user);
		return "User Updated!!!";
		}
	return "Access Denied";
	}

	@DeleteMapping("/DeleteUser/{id}")
	public String deleteUser(@RequestHeader(name="Authorization") String token1,@PathVariable int id) {
		
	if(validate(token1)){
		service.deleteUser(token1,id);
		return "User Deleted!!!";
		}
		return "Access Denied!!!";
	}
	
	@GetMapping("/getAllUser")
	public List<User> getAllUser(@RequestHeader(name="Authorization") String token1){
		if(validate(token1)){
			return service.getAllUser();
		}
		return new ArrayList<>();
	}
	
	@GetMapping("/getUser/{id}")
	public User getuserbyId(@RequestHeader(name="Authorization") String token1,@PathVariable int id) {
		if(validate(token1)){
		return service.getUserById(id);
		}
		return null;
	}
	
	@PostMapping(value = "/getUserDetails")
	public ResponseEntity <User> createtheUser(@Valid @RequestBody UserCredentials user) {
		User user1=service.getTheDetails(user);
		return  new ResponseEntity<>(user1,HttpStatus.OK);
	}

}


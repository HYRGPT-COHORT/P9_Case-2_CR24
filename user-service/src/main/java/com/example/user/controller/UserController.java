package com.example.user.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.user.dto.IssueResponseDTO;
import com.example.user.dto.LoginRequestDTO;
import com.example.user.dto.UserRequestDTO;
import com.example.user.dto.UserResponseDTO;
import com.example.user.entity.User;
import com.example.user.exception.DuplicateUserException;
import com.example.user.exception.NegativeValueFound;
import com.example.user.exception.NoUserFoundException;
import com.example.user.exception.UnAuthorizedUser;
import com.example.user.feign.IssueInterface;
import com.example.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	 UserService userService; //variable that refers to a UserService Object
	 IssueInterface issueInterface; //declares a reference to an object that implements IssueInterface

	 public UserController(UserService userService, IssueInterface issueInterface) {
		super();
		this.userService = userService;
		this.issueInterface = issueInterface;
	 }
	 
	 //1.Retrieve a list of all users
	 @GetMapping
	 public ResponseEntity<?> getAllUsers() throws NoUserFoundException{
		 List<User> users = userService.getAllUsers();
		 
		 //if no product was found
		 if(users.isEmpty()) {
			 return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No users found");
		 }
		 
		 List<UserResponseDTO> dtoList = users.stream()
		            .map(u -> {
		                UserResponseDTO dto = new UserResponseDTO();
		                dto.setName(u.getName());
		                dto.setEmail(u.getEmail());
		                dto.setProfileimage(u.getProfileimage());
		                dto.setRole(u.getRole());
		                return dto;
		            })
		            .collect(Collectors.toList());
		 
		 	//200
		    return ResponseEntity.status(HttpStatus.OK).body(dtoList);
	 }
	 
	 //2.Create a new user
	 @PostMapping
	 public ResponseEntity<?> createUser(@Valid @RequestBody UserRequestDTO userRequestDTO) throws DuplicateUserException {
		 Optional<User> u = userService.createUser(userRequestDTO);
		 
		 ModelMapper modelMapper = new ModelMapper();
		 
		 if(u.isPresent()) {
			 UserResponseDTO userdto = modelMapper.map(u, UserResponseDTO.class);
			 //201
			 return ResponseEntity.status(HttpStatus.CREATED).body(userdto);
		 }
		
		 else {
			 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create user.");
		 }
		 
	 }
	 
	 //3.Authenticate a user and log them in.
	 @PostMapping("/login")
	 public ResponseEntity<?> loginUser(@Valid @RequestBody LoginRequestDTO loginRequestDTO) throws UnAuthorizedUser {
		 Optional<LoginRequestDTO> user = userService.loginUser(loginRequestDTO);
		 
		 if(user.isPresent()) {
			 return ResponseEntity.ok("User is authorized to login.");
		 }
		 else {
			 //401
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Failed to authorize the user.");
		 }
		 
	 }
	 
	 //4. Retrieve details of a specific user by user ID
	 @GetMapping("/{userId}")
	 public ResponseEntity<?> getUserById(@PathVariable Integer userId) throws NoUserFoundException, NegativeValueFound {
		 Optional<User> p = userService.getUserById(userId);
		 
		 //if no product was found
		 if(p.isEmpty()) {
			 return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No products found");
		 }
		 ModelMapper modelMapper = new ModelMapper();
		 UserResponseDTO userdto = modelMapper.map(p, UserResponseDTO.class);
		 
		 //200
		 return ResponseEntity.status(HttpStatus.OK).body(userdto);
	 }
	 
	 //5.Retrieve issues assigned to a specific user by user Id.
	 @GetMapping("/{userId}/issues")
	 public ResponseEntity<List<IssueResponseDTO>> getIssuesByUserId(@PathVariable Integer userId) throws NoUserFoundException, NegativeValueFound{

	        User user = userService.getuserById(userId);
	        List<IssueResponseDTO> issues = issueInterface.getIssuesByAssignId(user.getUserid());
	        
	        //200
	        return ResponseEntity.ok(issues);
	    }
	 
	 
	 //6.Retrieve issues assigned to a specific user by username
	 @GetMapping("/username/{username}/issues")
	 public ResponseEntity<List<IssueResponseDTO>> getIssuesByProjectName(@PathVariable String username)
	            throws NoUserFoundException {

	        User user = userService.getUserByName(username);
	        List<IssueResponseDTO> issues = issueInterface.getIssuesByAssignId(user.getUserid());

	        return ResponseEntity.ok(issues);
	    }
	 
	 
}

package com.example.user.service;

import java.util.List;
import java.util.Optional;

import com.example.user.dto.LoginRequestDTO;
import com.example.user.dto.UserRequestDTO;
import com.example.user.entity.User;
import com.example.user.exception.DuplicateUserException;
import com.example.user.exception.NegativeValueFound;
import com.example.user.exception.NoUserFoundException;
import com.example.user.exception.UnAuthorizedUser;

public interface UserService {
	List<User> getAllUsers() throws NoUserFoundException;

	Optional<User> createUser(UserRequestDTO userRequestDTO) throws DuplicateUserException;

	Optional<LoginRequestDTO> loginUser(LoginRequestDTO loginRequestDTO) throws UnAuthorizedUser;

	Optional<User> getUserById(Integer userId) throws NoUserFoundException, NegativeValueFound;

	User getuserById(Integer userId) throws NoUserFoundException, NegativeValueFound;

	User getUserByName(String username) throws NoUserFoundException;

	
}

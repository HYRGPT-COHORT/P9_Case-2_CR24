package com.example.user.service;



import java.util.List;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.user.dto.LoginRequestDTO;
import com.example.user.dto.UserRequestDTO;
import com.example.user.entity.User;
import com.example.user.exception.DuplicateUserException;
import com.example.user.exception.NegativeValueFound;
import com.example.user.exception.NoUserFoundException;
import com.example.user.exception.UnAuthorizedUser;
import com.example.user.repository.UserRepository;

import jakarta.validation.Valid;

@Service
public class UserServiceImpl implements UserService{
	
	public UserRepository userRepository;
	
	
	public UserServiceImpl(UserRepository userrepository) {
		this.userRepository = userrepository;
	}

	@Override
	public List<User> getAllUsers() throws NoUserFoundException{
		if(userRepository.findAll()==null) {
			throw new NoUserFoundException("No product was found in the database.");
		}
		return userRepository.findAll();
	}

	@Override
	public Optional<User> createUser(UserRequestDTO userRequestDTO) throws DuplicateUserException {
		
	
		if(userRepository.findByEmail(userRequestDTO.getEmail()).isPresent()) {
			throw new DuplicateUserException("User already exists");
		}
		
		// Map DTO fields to Entity
		ModelMapper modelMapper = new ModelMapper();
		User newUser = modelMapper.map(userRequestDTO, User.class);
//				User newUser = new User(
//						userRequestDTO.getName(),
//						userRequestDTO.getEmail(),
//						userRequestDTO.getPassword(),
//						userRequestDTO.getProfileimage(),
//						userRequestDTO.getRole());
		
		return Optional.of(userRepository.save(newUser));
	}

	@Override
	public Optional<LoginRequestDTO> loginUser(@Valid LoginRequestDTO loginRequestDTO) throws UnAuthorizedUser{
		if(userRepository.findByEmailAndPasswordAndRole(loginRequestDTO.getEmail(), loginRequestDTO.getPassword(), loginRequestDTO.getRole()).isPresent()) 
		{
				return Optional.of(loginRequestDTO);
		}
			else {
				throw new UnAuthorizedUser("No such user found in database.");
			}
		
	}

	@Override
	public Optional<User> getUserById(Integer userId) throws NoUserFoundException, NegativeValueFound{
		
		if (userId == null) {
	        throw new NegativeValueFound("User Id cannot be null.");
	    }
	    if (userId <= 0) {
	        throw new NegativeValueFound("User Id cannot be negative or zero.");
	    }

	    Optional<User> u = userRepository.findById(userId);

	    if (u.isPresent()) {
	        return u;
	    } else {
	        throw new NoUserFoundException("No user of the id: " + userId + " found");
	    }
	}

	@Override
	public User getuserById(Integer userId) throws NoUserFoundException, NegativeValueFound{
		if(userId==null) {
			throw new NegativeValueFound("Useid cannot be null");
		}
		
		if(userId <=0) {
			throw new NegativeValueFound("UserId cannot be negative or zero");
		}
		User user = userRepository.findByUserid(userId);
	    if (user == null) {
	        throw new NoUserFoundException("No user with id: " + userId + " found");
	    }
	    return user;
	}

	@Override
	public User getUserByName(String username) throws NoUserFoundException {
		User user = userRepository.findByName(username);
	    if (user == null) {
	        throw new NoUserFoundException("No user with name: " + username);
	    }
	    return user;
	}



}

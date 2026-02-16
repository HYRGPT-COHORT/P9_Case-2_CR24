package com.example.user.repository;

import java.util.Optional;


//Inherits ready-made database operations (CRUD) from Java Persistence API (JPA) repository
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.user.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

	Optional<User> findByEmail(String email);

	Optional<User> findByEmailAndPasswordAndRole(String email, String password, String role);

	Optional<User> findByRole(String role);

	User findByUserid(Integer userid);

	User findByName(String name);

}

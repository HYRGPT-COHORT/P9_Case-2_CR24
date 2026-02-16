package com.example.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LoginRequestDTO {
	
	@NotBlank(message = "email is required")
    @Email(message = "email must be valid")
	private String email;
	
	@NotBlank(message = "password is required")
    @Size(min = 8, max = 15, message = "password must be 8 to 15 characters")	
	private String password;
	
	@NotBlank(message = "role is required")
    @Pattern(regexp = "^(Project Owner|Assignee)$", message = "role must be Project Owner|Assignee")
	private String role;

	public LoginRequestDTO() {
		super();
	}

	public LoginRequestDTO(
			@NotBlank(message = "email is required") @Email(message = "email must be valid") String email,
			@NotBlank(message = "password is required") @Size(min = 8, max = 15, message = "password must be 8 to 15 characters") String password,
			@NotBlank(message = "role is required") @Pattern(regexp = "^(Project Owner|Assignee)$", message = "role must be ADMIN or USER") String role) {
		super();
		this.email = email;
		this.password = password;
		this.role = role;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "LoginRequestDTO [email=" + email + ", password=" + password + ", role=" + role + "]";
	}
	
	

}

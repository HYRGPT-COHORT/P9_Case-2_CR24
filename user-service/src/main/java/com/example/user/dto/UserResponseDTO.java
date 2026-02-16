package com.example.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserResponseDTO {
	
	@NotBlank(message = "name is required")
	private String name;
	
	@NotBlank(message = "email is required")
    @Email(message = "email must be valid")
	private String email;
	
	@NotBlank(message = "profile image is required")
	private String profileimage;
	
	@NotBlank(message = "role is required")
    @Pattern(regexp = "^(Project Owner|Assignee)$", message = "role must be ADMIN or USER")
	private String role;
	
	
	public UserResponseDTO() {
		super();
	}


	public UserResponseDTO(String name, String email, String profileimage, String role) {
		super();
		this.name = name;
		this.email = email;
		this.profileimage = profileimage;
		this.role = role;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getProfileimage() {
		return profileimage;
	}


	public void setProfileimage(String profileimage) {
		this.profileimage = profileimage;
	}


	public String getRole() {
		return role;
	}


	public void setRole(String role) {
		this.role = role;
	}


	@Override
	public String toString() {
		return "UserResponseDTO [name=" + name + ", email=" + email + ", profileimage=" + profileimage + ", role="
				+ role + "]";
	}
	
	

}

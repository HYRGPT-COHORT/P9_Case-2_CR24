package com.example.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserRequestDTO {
	
	private int userid;
	
	@NotBlank(message = "name is required")
	private String name;
	
	@NotBlank(message = "email is required")
    @Email(message = "email must be valid")
	private String email;
	
	@NotBlank(message = "password is required")
    @Size(min = 8, max = 15, message = "password must be 8 to 15 characters")	
	private String password;
	
	@NotBlank(message = "profile image is required")
	private String profileimage;
	
	@NotBlank(message = "role is required")
    @Pattern(regexp = "^(Project Owner|Assignee)$", message = "role must be Project Owner or Assignee")
	private String role;
	
	
	public UserRequestDTO() {
		super();
	}


	public UserRequestDTO(int userid, String name, String email, String password, String profileimage, String role) {
		super();
		this.userid = userid;
		this.name = name;
		this.email = email;
		this.password = password;
		this.profileimage = profileimage;
		this.role = role;
	}


	public int getUserid() {
		return userid;
	}


	public void setUserid(int userid) {
		this.userid = userid;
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


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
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
		return "UserDTO [userid=" + userid + ", name=" + name + ", email=" + email + ", password=" + password
				+ ", profileimage=" + profileimage + ", role=" + role + "]";
	}
	
	

}

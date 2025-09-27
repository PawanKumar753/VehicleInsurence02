package com.insurence.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegisterDto {
	
	@NotNull(message = "User Name should not be null")
	@NotBlank(message = "Please Enter User name")
	private String userName;
	
	@Email(message = "Enter valid email id")
	@NotBlank(message = "Please Enter Email id")
	private String email;
	
	@Size(min = 6, message = "password should be at least 6 char")
	@NotNull(message = "Please Enter Password")
	private String password;

}

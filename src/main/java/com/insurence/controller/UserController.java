package com.insurence.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.insurence.configuration.JwtUtil;
import com.insurence.dto.IssueRequestDto;
import com.insurence.dto.IssueResponseDto;
import com.insurence.dto.MyPoliciesResponse;
import com.insurence.dto.PaymentRequestDto;
import com.insurence.dto.UserLoginDto;
import com.insurence.dto.UserResponseDto;
import com.insurence.dto.VerficationDto;
import com.insurence.entity.User;
import com.insurence.entity.UserNotifications;
import com.insurence.error.UserNotFoundException;
import com.insurence.repository.UserRepo;
import com.insurence.service.PolicyService;
import com.insurence.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService uService;
	@Autowired
	private PolicyService pService;
	@Autowired
	private JwtUtil jwtUtil;
	@Autowired
	private UserRepo uRepo;
	
	
	@PostMapping("/login")
	public ResponseEntity<UserResponseDto> loginUser(@Valid @RequestBody UserLoginDto request){
		
		return ResponseEntity.ok(uService.login(request));
	}
	
	
	@GetMapping("/getUser/{userId}")
	public ResponseEntity<User> getUser(@PathVariable Long userId){
		return ResponseEntity.ok(uService.getUser(userId));
	}

	@GetMapping("/myPolicies/{id}")
	public ResponseEntity<List<MyPoliciesResponse>> getMyPolicies(@PathVariable Long id){
		return ResponseEntity.ok(uService.getMyPolicies(id));
	}
	
	@PostMapping("/issuPolicy")
	public ResponseEntity<IssueResponseDto> issuePolicy(@RequestBody IssueRequestDto request){
		return ResponseEntity.ok(pService.issue(request));
	}
	
	
	@PostMapping("/verifyUser")
	public ResponseEntity<String> verifyUser(@RequestBody VerficationDto request){
		return ResponseEntity.ok(uService.verifyUser(request));
	}
	
	/*
	 * @GetMapping("/me") public ResponseEntity<UserResponseDto>
	 * getUserFromToke(Authentication authentication){ User user = (User)
	 * authentication.getPrincipal(); }
	 */
	
	@GetMapping("/getNotifications/{id}")
	public ResponseEntity<List<UserNotifications>> getAllNotifications(@PathVariable Long id){
		return ResponseEntity.ok(uService.getNotifications(id));
	}
	
	@GetMapping("/me")
	public ResponseEntity<UserResponseDto> getCurrentUser(Authentication authentication) {
		 String email = (String) authentication.getPrincipal(); // principal is String
		 User user = uRepo.findByEmail(email)
		                     .orElseThrow(() -> new UserNotFoundException("User not found"));
	    return ResponseEntity.ok(UserResponseDto.builder()
	    		.email(user.getEmail())
	    		.userId(user.getUserId())
	    		.userName(user.getUsername())
	    		.build()
	    		);
	}
	
	@PostMapping("/payment")
	public ResponseEntity<String> payment(@RequestBody PaymentRequestDto request){
		System.out.println("service::" + request);
		return ResponseEntity.ok(uService.payment(request));
	}
	
	
	
}

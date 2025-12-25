package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import com.example.demo.model.User;
import com.example.demo.services.UserService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

	private final UserService userService;
	
	public AdminController(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping("/users")
	public List<User> listUsers() {
		return userService.findAll();
	}
	
	@PutMapping("/users/{id}/status")
	public User updateStatus(
			@PathVariable String id,
			@RequestParam boolean active
			) {
		return userService.updateStatus(id, active);
	}
}

package com.ZestIndiaTask.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ZestIndiaTask.Entity.User;
import com.ZestIndiaTask.Security.JwtUtil;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("/login")
	public Map<String, String> login(@RequestBody User req) {

	    if (req.getUsername().equals("admin")
	            && req.getPassword().equals("admin")) {

	        String token = jwtUtil.generateToken(req.getUsername());

	        return Map.of("token", token);
	    }

	    throw new RuntimeException("Invalid Credentials");
	}
}

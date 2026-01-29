package com.example.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.AuthResponse;
import com.example.entity.Demo;
import com.example.entity.RefreshToken;
import com.example.service.DemoService;
import com.example.service.JWTService;
import com.example.service.RefreshTokenService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class DemoController {

	@Autowired
	DemoService service;

	@Autowired
	RefreshTokenService refreshService;

	@Autowired
	JWTService jwtService;

	@GetMapping("/")
	public List<Demo> hello() {
		return service.getData();
	}

	@PostMapping("/save")
	public void saveData(@RequestBody Demo demo) {
		service.addDemo(demo);
	}

	@GetMapping("/csrf")
	public CsrfToken token(HttpServletRequest request) {
		return (CsrfToken) request.getAttribute("_csrf");
	}

	@PostMapping("/login")
	public AuthResponse login(@RequestBody Demo demo) {
		return service.verify(demo);
	}

	@PostMapping("/refresh")
	public AuthResponse refresh(@RequestBody Map<String, String> request) {

		String refreshToken = request.get("refreshToken");

		RefreshToken token = refreshService.validateRefreshToken(refreshToken);

		String newAccessToken = jwtService.generateToken(token.getUsername());

		return new AuthResponse(newAccessToken, refreshToken);
	}

}

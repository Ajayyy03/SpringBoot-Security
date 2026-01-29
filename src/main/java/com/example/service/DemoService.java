package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.dto.AuthResponse;
import com.example.entity.Demo;
import com.example.entity.RefreshToken;
import com.example.repository.DemoRepository;

@Service
public class DemoService {

	@Autowired
	DemoRepository repo;

	@Autowired
	AuthenticationManager authManager;

	@Autowired
	JWTService jwtService;

	@Autowired
	RefreshTokenService refreshService;

	BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

	public void addDemo(Demo demo) {
		demo.setPassword(encoder.encode(demo.getPassword()));
		repo.save(demo);
	}

	public List<Demo> getData() {
		return repo.findAll();
	}

	public AuthResponse verify(Demo demo) {
		
		String accessToken = null;

		Authentication authentication = authManager
				.authenticate(new UsernamePasswordAuthenticationToken(demo.getName(), demo.getPassword()));

		if (authentication.isAuthenticated()) {
			accessToken = jwtService.generateToken(demo.getName());
		}

		RefreshToken refreshToken = refreshService.createRefreshToken(demo.getName());
		System.out.println("Access Token ==> "+accessToken);
		System.out.println("Refresh Token ==> "+refreshToken.getToken());
		return new AuthResponse(accessToken, refreshToken.getToken());
	}

}

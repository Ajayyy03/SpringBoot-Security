package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.entity.Demo;
import com.example.entity.UserPrincipal;
import com.example.repository.DemoRepository;

@Service
public class MyUserDetailsService implements UserDetailsService {
	
	@Autowired
	DemoRepository repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Demo demo = repo.getByName(username);
		
		if(demo==null) {
			throw new UsernameNotFoundException(username+"not found in db");
		}
		
		return new UserPrincipal(demo);
	}

}

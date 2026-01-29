package com.example.entity;

import java.util.Collection;
import java.util.Collections;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class UserPrincipal implements UserDetails {
	
	private Demo demo;
	
	public UserPrincipal(Demo demo) {
		this.demo  = demo;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Collections.singleton(new SimpleGrantedAuthority("ROLE_"+demo.getName()));
	}

	@Override
	public @Nullable String getPassword() {
		return demo.getPassword();
	}

	@Override
	public String getUsername() {
		return demo.getName();
	}

}

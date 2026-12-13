package com.tzu.domain;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

//封裝使用者登入驗證 OK識別物件(包含有UserName/Password/Roles)
public class AppUsers implements UserDetailsService{
	//attribute
	private String userName;
	private String password;
	private String[] roles;
	//屬性注入Property Injection
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		//使用Users.Buildr 朝狀類別 工廠模式類別
		UserDetails userDetails=User.builder()
		.password(password)
		.username(username)
		.roles(roles)
		.build();
		return userDetails;
	}


	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String[] getRoles() {
		return roles;
	}


	public void setRoles(String[] roles) {
		this.roles = roles;
	}
}
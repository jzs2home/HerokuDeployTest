package com.tzu.domain;

import org.springframework.security.core.AuthenticatedPrincipal;

//結合一個特定的使用者UserDetails 注入相對的UserName
public class AppPrincipal implements AuthenticatedPrincipal{
	//Data Field
	private String name;
	//建構子注入
	public AppPrincipal(String name) {
		this.name=name;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return name;
	}

}
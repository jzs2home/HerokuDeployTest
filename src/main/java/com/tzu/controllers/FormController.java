package com.tzu.controllers;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.tzu.domain.AppPrincipal;
import com.tzu.domain.AppUserHandler;
import com.tzu.domain.MemberJpaRepository;


@Controller
public class FormController {
	
	@Autowired
	private MemberJpaRepository memberRepo;
	
	@RequestMapping(path="/mylogin",method= {RequestMethod.GET,RequestMethod.POST})
	public String login(String userName,String password) {
		//第一次請求
		if(userName==null) {
			return "login";
		}else
		{
			System.out.println(userName);
			//TODO 進行登入驗證
				if (isValid(userName,password)) {
					return "redirect:/customers/qry/country";
				}
				return "login";
		}
	}
	//進行安全性驗證
	@RequestMapping(path="/mylogin/uservalid",method= {RequestMethod.POST,RequestMethod.GET})
	public String userValid(String userName,String password) {
		System.out.println("登入帳號:"+userName);
		//進行使用者驗證
		//安全性設定(Identity/Roles/Principal/ Context...
		return "ok";
	}
	
	public boolean isValid(String userName,String password) {
		//建構自訂UserDetailsService 
		AppUserHandler userService=new AppUserHandler();
		Collection<? extends GrantedAuthority> authorties=null;
		//注入Jap
		userService.setMemberRepo(memberRepo);
		//透過服務取出UserDetails物件
			UserDetails userDetails;
			try {
				userDetails=userService.loadUserByUsername(userName);
			} catch (UsernameNotFoundException e) {
				return false;
			}
		//進行雙重驗證
		if(userDetails==null) {
			//沒有這一個會員
				return false;
		}else {
			//驗證密碼
			if(password.equals(userDetails.getPassword())) {
				//2.建構Principal(當事者)
				AppPrincipal principal=new AppPrincipal(userDetails.getUsername());
				//3.準備授權許可證(RBAC role base Access Control)
				authorties=userDetails.getAuthorities();
				//4.TODO 封裝當事者與使用者 與授權令牌Token 進入一個貫穿應用系統Context 正式的Token(令牌)
				UsernamePasswordAuthenticationToken token=
						new UsernamePasswordAuthenticationToken(
								principal,
								userDetails,
								authorties
								);
				//5需要一個代表跟前端有關(透過Thread)封裝安全性資訊 可以貫穿整個應用系統
				SecurityContext context=SecurityContextHolder.getContext();
				//這一個Context帶相對令牌
				context.setAuthentication(token);
				System.out.println(context.getAuthentication().isAuthenticated());
				
				
			}else {
				//偽造身分
					return false;
			}
		}
			
		
		return true;
	}
}

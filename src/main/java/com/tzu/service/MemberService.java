package com.tzu.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.tzu.domain.AppPrincipal;
import com.tzu.domain.AppUserHandler;
import com.tzu.domain.MemberJpaRepository;

@RestController
public class MemberService {
	//注入依賴的Jpa
	@Autowired
	private MemberJpaRepository memberRepo;
	
	//使用登入驗證作業
	@GetMapping(path="/api/member/uservalid/{username}/{pwd}/rawdata",produces="application/json")
	public Collection<? extends GrantedAuthority> userVaid(@PathVariable(name="username")String userName,@PathVariable(name="pwd")String password) {
		//建構自訂UserDetailsService 
		AppUserHandler userService=new AppUserHandler();
		Collection<? extends GrantedAuthority> authorties=null;
		//注入Jap
		userService.setMemberRepo(memberRepo);
		//透過服務取出UserDetails物件
		UserDetails userDetails=userService.loadUserByUsername(userName);
		//進行雙重驗證
		if(userDetails==null) {
			//沒有這一個會員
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
				
			}
		}
			
		
		return authorties;
	}

}

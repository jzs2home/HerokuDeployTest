package com.tzu.domain;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

//進行會員資料查詢 借助屬性注入JPA 
public class AppUserHandler implements UserDetailsService {
	private MemberJpaRepository memberRepo;
	//透過屬性注入setXxxx
	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		MemberIdentity member=memberRepo.findByUserName(username);
		UserDetails userDetails=null;
		//判斷是否有找到
		if(member==null) {
			throw new UsernameNotFoundException("查無該使用者帳戶");
		}else {
			//產生回應的UserDetails
			String[] roles=member.getRoles().split(",");
			userDetails=User.builder()
					.username(member.getUserName())
					.password(member.getPassword())
					.roles(roles)
					.build();
			
		}
		return userDetails;
	}


	public void setMemberRepo(MemberJpaRepository memberRepo) {
		this.memberRepo = memberRepo;
	}

}

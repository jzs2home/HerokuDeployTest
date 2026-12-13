package com.tzu.domain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MemberJpaRepository extends JpaRepository<MemberIdentity,String>{
	public MemberIdentity findByUserName(String userName);
}

package com.tzu.domain;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface CustomersRepository extends JpaRepository<Customers,String>{
	
	
	//改寫方法(抽象方法)
	List<Customers> findAll();
	//單筆查詢
	Customers findByCustomerid(String customerid);
	//依照國家別查詢
		List<Customers> findByCountry(String country);
		Customers save(Customers customer);
}


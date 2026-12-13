package com.tzu.domain;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CustomersRepo implements DBRepository<Customers,String> {
	//Attribute as Data Field
	@Autowired
	private JdbcTemplate template;
	
	public CustomersRepo() {
		System.out.println("Customes Repository建構了...");
	}
	
//	//屬性注入 Property Injection(setXxx getXxxx xxx is Property
//	@Override
//	public void setJdbcTemplate(JdbcTemplate template) {
//		this.template=template;
//		
//	}

	@Override
	public boolean insert(Customers entity) throws DataAccessException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Customers selectForObject(String key) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Customers> selectForList(String key) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean update(Customers entity) throws DataAccessException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int delete(String key) throws DataAccessException {
		System.out.println(template);
		//刪除作業
		int affect=this.template.update("delete from customers where customerid=?",key);
		return affect;
	}

	public JdbcTemplate getTemplate() {
		return template;
	}
	

}

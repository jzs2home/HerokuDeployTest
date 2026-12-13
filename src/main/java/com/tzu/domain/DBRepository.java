package com.tzu.domain;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
//進行泛型設定Generic
public interface DBRepository<T,K> {
	//屬性setXxxx()注入規範 注入 Jdbctemplate
	//public void setJdbcTemplate(JdbcTemplate template);
	//CRUD方法
	public boolean insert(T entity) throws  DataAccessException;
	//查詢 單筆查詢 配合Key
	public T selectForObject(K key) throws  DataAccessException;
	//多筆查詢
	public List<T> selectForList(K key) throws  DataAccessException;
	//修改
	public boolean update(T entity) throws  DataAccessException;
	public int delete(K key) throws  DataAccessException;

}
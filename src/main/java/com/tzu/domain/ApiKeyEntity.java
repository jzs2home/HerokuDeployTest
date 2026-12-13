package com.tzu.domain;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//Mapping Table Entity class(JPA)
@Entity
@Table(name="apikey")
public class ApiKeyEntity {
	//Data Field
	@Id
	@Column(name="clientid")
	private String clientId;
	@Column(name="key")
	private String key;
	public String getClientId() {
		return clientId;
	}
	public void setClientId(String clientId) {
		this.clientId = clientId;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
}

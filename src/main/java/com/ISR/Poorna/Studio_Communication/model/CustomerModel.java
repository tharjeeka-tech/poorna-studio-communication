package com.ISR.Poorna.Studio_Communication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer_tbl")
public class CustomerModel {
 
	@Id
	@Column(name = "customerId")
	private String customerId;
	
	@Column(name = "cName")
	private String cName;
	
	@Column(name = "cPhone")
	private String cPhone;
	
	@Column(name = "cAddress")
	private String cAddress;
	
	@Column(name = "cEmail")
	private String cEmail;
	
	@Column(name = "cPassword")
	private String cPassword;
	public CustomerModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getcName() {
		return cName;
	}
	public void setcName(String cName) {
		this.cName = cName;
	}
	public String getcPhone() {
		return cPhone;
	}
	public void setcPhone(String cPhone) {
		this.cPhone = cPhone;
	}
	public String getcAddress() {
		return cAddress;
	}
	public void setcAddress(String cAddress) {
		this.cAddress = cAddress;
	}
	public String getcEmail() {
		return cEmail;
	}
	public void setcEmail(String cEmail) {
		this.cEmail = cEmail;
	}
	public String getcPassword() {
		return cPassword;
	}
	public void setcPassword(String cPassword) {
		this.cPassword = cPassword;
	}
	
	
}

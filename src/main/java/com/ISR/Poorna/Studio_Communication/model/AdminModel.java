package com.ISR.Poorna.Studio_Communication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "admin_tbl")
public class AdminModel {
	@Id
	
	@Column(name = "adminId")
	private String adminId;
	
	@Column(name = "adminName")
	private String adminName;
	
	@Column(name = "adminEmail")
	private String adminEmail;
	
	@Column(name = "adminPassword")
	private String adminPassword;
	public AdminModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getAdminId() {
		return adminId;
	}
	public void setAdminId(String adminId) {
		this.adminId = adminId;
	}
	public String getAdminName() {
		return adminName;
	}
	public void setAdminName(String adminName) {
		this.adminName = adminName;
	}
	public String getAdminEmail() {
		return adminEmail;
	}
	public void setAdminEmail(String adminEmail) {
		this.adminEmail = adminEmail;
	}
	public String getAdminPassword() {
		return adminPassword;
	}
	public void setAdminPassword(String adminPassword) {
		this.adminPassword = adminPassword;
	}


}

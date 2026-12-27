package com.ISR.Poorna.Studio_Communication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "service_tbl")
public class ServiceModel {
	
	@Id
	@Column(name = "serviceId")
	private String serviceId;
	
	@Column(name = "sName")
	private String sName;
	
	@Column(name = "sPrice")
	private String sPrice;
	
	@Column(name = "sDescription")
	@Size(min = 50, max = 1000, message = "Description must be between 50 and 1000 characters")
	private String sDescription;
	
	@Column(name = "sStatus")
	private String sStatus;
	public ServiceModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getServiceId() {
		return serviceId;
	}
	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
	}
	public String getsPrice() {
		return sPrice;
	}
	public void setsPrice(String sPrice) {
		this.sPrice = sPrice;
	}
	public String getsStatus() {
		return sStatus;
	}
	public void setsStatus(String sStatus) {
		this.sStatus = sStatus;
	}
	public String getsDescription() {
		return sDescription;
	}
	public void setsDescription(String sDescription) {
		this.sDescription = sDescription;
	}
	
	

}

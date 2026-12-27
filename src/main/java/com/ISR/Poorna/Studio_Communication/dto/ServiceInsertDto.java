package com.ISR.Poorna.Studio_Communication.dto;

import jakarta.validation.constraints.NotBlank;

public class ServiceInsertDto {
	
	@NotBlank(message = "Enter the Service ID.")
	private String serviceId;
	
	@NotBlank(message = "Enter the Service.")
	private String sName;
	
	@NotBlank(message = "Enter the Price.")
	private String sPrice;
	
	@NotBlank(message = "Enter the Description.")
	private String sDescription;
	
	@NotBlank(message = "Enter the Status.")
	private String sStatus;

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

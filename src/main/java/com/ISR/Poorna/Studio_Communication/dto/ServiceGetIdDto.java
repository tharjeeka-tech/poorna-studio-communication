package com.ISR.Poorna.Studio_Communication.dto;

import jakarta.validation.constraints.NotBlank;

public class ServiceGetIdDto {

	@NotBlank(message = "Enter the Service ID.")
	private String serviceId;

	public String getServiceId() {
		return serviceId;
	}

	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}
	
	
}

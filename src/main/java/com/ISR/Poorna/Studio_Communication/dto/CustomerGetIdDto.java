package com.ISR.Poorna.Studio_Communication.dto;

import jakarta.validation.constraints.NotBlank;

public class CustomerGetIdDto {

	@NotBlank(message = "Enter the ID.")
	private String customerId;

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	
	
}

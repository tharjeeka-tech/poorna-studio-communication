package com.ISR.Poorna.Studio_Communication.dto;

import jakarta.validation.constraints.NotBlank;

public class PaymentGetIdDto {
	

	@NotBlank(message = "Enter the Payment ID.")
	private String paymentId;

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}
	
	

}

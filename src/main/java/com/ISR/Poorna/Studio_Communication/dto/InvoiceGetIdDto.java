package com.ISR.Poorna.Studio_Communication.dto;

import jakarta.validation.constraints.NotBlank;


public class InvoiceGetIdDto {
	
	@NotBlank(message = "Enter the Invoice ID.")
	private String invoiceId;

	public String getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}
	
	

}

package com.ISR.Poorna.Studio_Communication.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PaymentInsertDto {

	@NotBlank(message = "Enter the Payment ID.")
	private String paymentId;
	
	@NotBlank(message = "Enter the Invoice ID.")
	private String invoiceId;
	
	@NotNull(message = "Enter the Payment Amount.")
	private BigDecimal paidAmount;
	
	@NotBlank(message = "Enter the Payment Date.")
	private String paymentDate;
	
	@NotBlank(message = "Select the Payment Method..")
	private String paymentMethod;	
	
	@NotBlank(message = "Select the Payment Status.")
	private String status;

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public String getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}

	public BigDecimal getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(BigDecimal paidAmount) {
		this.paidAmount = paidAmount;
	}

	public String getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	
	
}

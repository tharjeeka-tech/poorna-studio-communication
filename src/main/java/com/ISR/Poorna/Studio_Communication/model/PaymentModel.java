package com.ISR.Poorna.Studio_Communication.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "payment_tbl")
public class PaymentModel {
	
	@Id
	@Column(name = "paymentId")
	private String paymentId;
	
	@Column(name = "invoiceId")
	private String invoiceId;
	
	@Column(name = "paidAmount")
	private BigDecimal paidAmount;
	
	@Column(name = "paymentDate")
	private String paymentDate;
	
	@Column(name = "paymentMethod")
	private String paymentMethod;
	
	@Column(name = "status")
	private String status;

	public PaymentModel() {
		super();
		// TODO Auto-generated constructor stub
	}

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

package com.ISR.Poorna.Studio_Communication.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "invoice_tbl")
public class InvoiceModel {
	
	@Id
	@Column(name = "invoiceId")
	private String invoiceId;
	
	@Column(name = "bookingId")
	private String bookingId;
	
	@Column(name = "basicAmount",  nullable = false, precision = 10, scale = 2)
	private BigDecimal basicAmount;

	@Column(name = "discountPercent", nullable = false, precision = 10, scale = 2)
	private BigDecimal discountPercent;
	
	@Column(name = "netAmount", nullable = false, precision = 10, scale = 2)
	private BigDecimal netAmount;	
	
	@Column(name = "invoiceDate")
	private String invoiceDate;

	public InvoiceModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getBookingId() {
		return bookingId;
	}

	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}

	public BigDecimal getBasicAmount() {
		return basicAmount;
	}

	public void setBasicAmount(BigDecimal basicAmount) {
		this.basicAmount = basicAmount;
	}

	public BigDecimal getDiscountPercent() {
		return discountPercent;
	}

	public void setDiscountPercent(BigDecimal discountPercent) {
		this.discountPercent = discountPercent;
	}

	public BigDecimal getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(BigDecimal netAmount) {
		this.netAmount = netAmount;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	
}

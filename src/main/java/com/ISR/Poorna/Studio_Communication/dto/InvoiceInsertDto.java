package com.ISR.Poorna.Studio_Communication.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class InvoiceInsertDto {
	
	@NotBlank(message = "Enter the Invoice ID.")
	private String invoiceId;
	
	@NotBlank(message = "Enter the Booking ID.")
	private String bookingId;

    @NotNull(message = "Basic Amount is required")
    @DecimalMin(value = "0.0", message = "Must be >= 0")
	private BigDecimal basicAmount;

    @NotNull(message = "Discount Amount is required")
    @DecimalMin(value = "0.0", message = "Must be >= 0")
	private BigDecimal discountPercent;
	
	@NotBlank(message = "Enter the Admin Invoice Date.")
	private String invoiceDate;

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

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	
}

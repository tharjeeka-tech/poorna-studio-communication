package com.ISR.Poorna.Studio_Communication.dto;

import jakarta.validation.constraints.NotBlank;

public class BookingInsertDto {
	
	@NotBlank(message = "Enter the Booking ID.")
	 private String bookingId;
	
	@NotBlank(message = "Enter the Customer ID.")
	private String customerId;
	
	@NotBlank(message = "Enter the Service ID.")
	private String serviceId;
	
	@NotBlank(message = "Enter the Booing Date.")
	private String bookingDate;
	
	@NotBlank(message = "Enter the Event Date.")
	private String eventDate;
	
	@NotBlank(message = "Enter the Booking Status.")
	private String bookingStatus;

	public String getBookingId() {
		return bookingId;
	}

	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getServiceId() {
		return serviceId;
	}

	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	public String getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(String bookingDate) {
		this.bookingDate = bookingDate;
	}

	public String getEventDate() {
		return eventDate;
	}

	public void setEventDate(String eventDate) {
		this.eventDate = eventDate;
	}

	public String getBookingStatus() {
		return bookingStatus;
	}

	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}
	
	

}

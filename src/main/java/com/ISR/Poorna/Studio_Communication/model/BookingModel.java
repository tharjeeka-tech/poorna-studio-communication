 package com.ISR.Poorna.Studio_Communication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "booking_tbl")
public class BookingModel {
	@Id
	
	@Column(name = "bookingId")
	private String bookingId;
	
	@Column(name = "customerId")
	private String customerId;
	
	@Column(name = "serviceId")
	private String serviceId;
	
	@Column(name = "bookingDate")
	private String bookingDate;
	
	@Column(name = "eventDate")
	private String eventDate;
	
	@Column(name = "bookingStatus")
	private String bookingStatus;
	public BookingModel() {
		super();
		// TODO Auto-generated constructor stub
	}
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

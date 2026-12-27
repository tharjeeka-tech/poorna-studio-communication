package com.ISR.Poorna.Studio_Communication.dto;

import jakarta.validation.constraints.NotBlank;

public class DeliveryUpdateDto {
	
	@NotBlank(message = "Enter the Delivery ID.")
	private String deliveryId;
	
	@NotBlank(message = "Enter the Payment ID.")
	private String paymentId;
	
	@NotBlank(message = "Enter the Custom ID.")
	private String customerId;
	
	@NotBlank(message = "Enter the Delivery Address.")
	private String deliveryAddress;
	
	@NotBlank(message = "Enter the Delivery Method.")
	private String deliveryMethod;
	
	@NotBlank(message = "Enter the Delivery Status.")
	private String deliveryStatus;
	
	@NotBlank(message = "Enter the Date.")
	private String date;
	
	@NotBlank(message = "Enter the Tracking no.")
	private String trackingNo;
	
	@NotBlank(message = "Enter the Remark.")
	private String remark;

	public String getDeliveryId() {
		return deliveryId;
	}

	public void setDeliveryId(String deliveryId) {
		this.deliveryId = deliveryId;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getDeliveryAddress() {
		return deliveryAddress;
	}

	public void setDeliveryAddress(String deliveryAddress) {
		this.deliveryAddress = deliveryAddress;
	}

	public String getDeliveryMethod() {
		return deliveryMethod;
	}

	public void setDeliveryMethod(String deliveryMethod) {
		this.deliveryMethod = deliveryMethod;
	}

	public String getDeliveryStatus() {
		return deliveryStatus;
	}

	public void setDeliveryStatus(String deliveryStatus) {
		this.deliveryStatus = deliveryStatus;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTrackingNo() {
		return trackingNo;
	}

	public void setTrackingNo(String trackingNo) {
		this.trackingNo = trackingNo;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	

}

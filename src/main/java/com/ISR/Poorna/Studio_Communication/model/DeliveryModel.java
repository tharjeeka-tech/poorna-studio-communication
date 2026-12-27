package com.ISR.Poorna.Studio_Communication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "delivery_tbl")
public class DeliveryModel {
	
	@Id
	
	@Column(name = "deliveryId")
	private String deliveryId;
	
	@Column(name = "paymentId")
	private String paymentId;
	
	@Column(name = "customerId")
	private String customerId;
	
	@Column(name = "deliveryAddress")
	private String deliveryAddress;
	
	@Column(name = "deliveryMethod")
	private String deliveryMethod;
	
	@Column(name = "deliveryStatus")
	private String deliveryStatus;
	
	@Column(name = "date")
	private String date;
	
	@Column(name = "trackingNo")
	private String trackingNo;
	
	@Column(name = "remark")
	private String remark;

	public DeliveryModel() {
		super();
		// TODO Auto-generated constructor stub
	}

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

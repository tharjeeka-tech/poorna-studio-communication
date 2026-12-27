package com.ISR.Poorna.Studio_Communication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CustomerInsertDto {
	
	@NotBlank(message = "Enter the ID.")
	private String customerId;
	
	@NotBlank(message = "Enter the Name.")
	private String cName;
	
	@NotBlank(message = "Enter the Phone No.")
	@Pattern(regexp = "^[0-9]{10}$", message = "Invalid Phone No.")
	private String cPhone;
	
	@NotBlank(message = "Enter the Address.")
	private String cAddress;
	
	@NotBlank(message = "Enter the Email.")
	@Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@"
			+ "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "Invalid email format")
	private String cEmail;
	
	@NotBlank(message = "Enter the Password.")
	@Pattern( regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).{4,}$",
		    message = "Password must contain at least:\n-1 digit\n-1 lowercase\n-1 "
		    		+ "uppercase\n-1 special character\n-Minimum 4 characters")
	private String cPassword;

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getcName() {
		return cName;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}

	public String getcPhone() {
		return cPhone;
	}

	public void setcPhone(String cPhone) {
		this.cPhone = cPhone;
	}

	public String getcAddress() {
		return cAddress;
	}

	public void setcAddress(String cAddress) {
		this.cAddress = cAddress;
	}

	public String getcEmail() {
		return cEmail;
	}

	public void setcEmail(String cEmail) {
		this.cEmail = cEmail;
	}

	public String getcPassword() {
		return cPassword;
	}

	public void setcPassword(String cPassword) {
		this.cPassword = cPassword;
	}
	
	

}

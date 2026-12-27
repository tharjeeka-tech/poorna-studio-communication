package com.ISR.Poorna.Studio_Communication.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.ISR.Poorna.Studio_Communication.dto.AdminLoginDto;
import com.ISR.Poorna.Studio_Communication.model.BookingModel;
import com.ISR.Poorna.Studio_Communication.model.CustomerModel;
import com.ISR.Poorna.Studio_Communication.model.PaymentModel;
import com.ISR.Poorna.Studio_Communication.repository.AdminRepository;
import com.ISR.Poorna.Studio_Communication.repository.BookingRepository;
import com.ISR.Poorna.Studio_Communication.repository.CustomerRepository;
import com.ISR.Poorna.Studio_Communication.repository.PaymentRepository;

import jakarta.validation.Valid;

@Controller
public class AdminController {
	
	@Autowired
	private AdminRepository adminRepository;
	
	@Autowired
	private BookingRepository bookingRepository;
	
	@Autowired
	private PaymentRepository paymentRepository;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@GetMapping("/adminLogin")
	public String adminLogin(Model model) {
		model.addAttribute("loginDto", new AdminLoginDto());
		return "AdminLogin";
	}

	@PostMapping("/adminlogin")
	public String adminlogin(Model model,
			@Valid @ModelAttribute("loginDto") AdminLoginDto loginDto,
			BindingResult result) {
		
		if(result.hasErrors()) {
			return "AdminLogin";
		}
		

		Map<String, String> res = adminRepository.adminLogin(loginDto.getAdminEmail(), loginDto.getAdminPassword());
		 if (res != null &&
	        res.get("result") != null &&
	        res.get("result").contains("LOGIN SUCCESSFULLY")) {

	        return "redirect:/adminDashboard";
	    }

		 model.addAttribute("res", res);
		 model.addAttribute("loginDto", loginDto);		
		return "AdminLogin";
	}
	
	
	@GetMapping("/adminDashboard")
	public String adminDashboard(Model model) {
		
		/* booking */
		List<BookingModel> bookingList = bookingRepository.bookingAll();
		model.addAttribute("bookingList", bookingList);
		
		int totalBooking = bookingList.size();

	    long pendingBooking = bookingList.stream()
	            .filter(b -> "Pending".equalsIgnoreCase(b.getBookingStatus()))
	            .count();

	    model.addAttribute("totalBooking", totalBooking);
	    model.addAttribute("pendingBooking", pendingBooking);
	    
		/* payment */
	    List<PaymentModel> paymentList = paymentRepository.paymentAll();
	    model.addAttribute("paymentList", paymentList);
	    
	    int totalPayment = paymentList.size();
	    long pendingPayemnt = paymentList.stream()
	    		.filter(p -> "pending".equalsIgnoreCase(p.getStatus()))
	    		.count();
	    
		model.addAttribute("totalPayment", totalPayment);
		model.addAttribute("pendingPayemnt", pendingPayemnt);
	    
		return "AdminDashboard";
	}
	
	@GetMapping("/ReportDashboard")
	public String ReportDashboard(Model model) {				
		 List<CustomerModel> cusList = customerRepository.customerAll();
		 model.addAttribute("cusList", cusList);
		 
		 List<BookingModel> bookingList = bookingRepository.bookingAll();
		 model.addAttribute("bookingList", bookingList);
		 
		 List<PaymentModel> payList = paymentRepository.paymentPending();
		 model.addAttribute("payList", payList);
		return "ReportDashboard";
	}
}

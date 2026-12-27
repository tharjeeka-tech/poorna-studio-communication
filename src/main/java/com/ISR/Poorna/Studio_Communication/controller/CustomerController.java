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
import org.springframework.web.bind.annotation.RequestParam;

import com.ISR.Poorna.Studio_Communication.dto.CustomerGetIdDto;
import com.ISR.Poorna.Studio_Communication.dto.CustomerInsertDto;
import com.ISR.Poorna.Studio_Communication.dto.CustomerLoginDto;
import com.ISR.Poorna.Studio_Communication.model.CustomerModel;
import com.ISR.Poorna.Studio_Communication.model.ServiceModel;
import com.ISR.Poorna.Studio_Communication.repository.CustomerRepository;
import com.ISR.Poorna.Studio_Communication.repository.ServiceRepository;

import PS.AES;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class CustomerController {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private ServiceRepository serviceRepository;
	

	@GetMapping("/cusSignup")
	public String cusSignup(Model model) {
		model.addAttribute("insertDto", new CustomerInsertDto());
		return "CusSignup";
	}
	
	@PostMapping("/cusInsert")
	public String cusInsert(Model model,
			@Valid @ModelAttribute("insertDto") CustomerInsertDto insertDto,
			BindingResult result) {
		
		if(result.hasErrors()) {
			return "CusSignup";
		}
		
		String password;
	    try {
	        password = AES.encrypt(insertDto.getcPassword());
	    } catch (Exception e) {
	        model.addAttribute("error", "Encryption failed");
	        return "CusSignup";
	    }
		
		String res = customerRepository.customerInsert(insertDto.getCustomerId(),
													insertDto.getcName(),
													insertDto.getcPhone(),
													insertDto.getcAddress(), 
													insertDto.getcEmail(), 
													password);
		
	    if (res != null) {
			 return "redirect:/cusSignin"; 
	    } else {
	        model.addAttribute("error", "Registration failed");
	        return "CusSignup";
	    }
	}
	
	
	@GetMapping("/cusSignin")
	public String cusSignin(Model model) {
		model.addAttribute("loginDto", new CustomerLoginDto());
		return "CusSignin";
	}
	
	@PostMapping("/cusLogin")
	public String cusLogin(Model model,
	        @Valid @ModelAttribute("loginDto") CustomerLoginDto loginDto,
	        BindingResult result,
	        HttpSession session) {

	    if (result.hasErrors()) {
	        return "CusSignin";
	    }

	    String password;
	    try {
	        password = AES.encrypt(loginDto.getcPassword());
	    } catch (Exception e) {
	        model.addAttribute("error", "Password encryption failed");
	        return "CusSignin";
	    }

	    Map<String, String> res = customerRepository.customerLogin(loginDto.getcEmail(), password);

	    if (res != null &&
	        res.get("result") != null &&
	        res.get("result").contains("LOGIN SUCCESSFULLY")) {
	    	
	    	session.setAttribute("customerName", res.get("cName"));
	    	session.setAttribute("customerEmail", loginDto.getcEmail());

	        return "redirect:/customerDashboard";
	    }

	    model.addAttribute("res", "Invalid Email or Password");
	    model.addAttribute("loginDto", loginDto);
	    return "CusSignin";
	}
	
	
	@GetMapping("/customerDashboard")
	public String customerDashboard(@RequestParam(required = false) String serviceId, Model model,
			HttpSession session) {
		
		  String name= (String) session.getAttribute("customerName");
		    if(name== null) {
		    	return "redirect:/cusSignin";
		    }	    
		  
		  List<ServiceModel> serviceList = serviceRepository.getAllServices();
	        model.addAttribute("serviceList", serviceList);

	        if (serviceId != null) {
	            List<ServiceModel> list = serviceRepository.serviceGetId(serviceId);
	            if (!list.isEmpty()) {
	                model.addAttribute("selectedService", list.get(0));
	            }
	        }
	        model.addAttribute("name", name);
		return "CustomerDashboard";
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
	    session.invalidate(); 
	    return "redirect:/cusSignin";
	}
	
	
	 
	@GetMapping("/CustomerReset")
	public String customerReset(Model model) {
		model.addAttribute("insertDto", new CustomerInsertDto());
		model.addAttribute("getIdDto", new CustomerGetIdDto());
		return "CustomerReset";
	}
	
	@PostMapping("/customerSearch")
	public String customerSearch(Model model,
			@Valid @ModelAttribute("getIdDto") CustomerGetIdDto getIdDto,
			BindingResult result) {
		model.addAttribute("insertDto", new CustomerInsertDto());
		
		if(result.hasErrors()) {
			return "CustomerReset";
		}
		
		 List<CustomerModel> customers =
		            customerRepository.customerGetId(getIdDto.getCustomerId());
		
		if(customers==null || customers.isEmpty()) {
			model.addAttribute("res", "This id is not found.");
			model.addAttribute("insertDto", new CustomerInsertDto());
			return "CustomerReset";
		}
		
		CustomerModel customer = customers.get(0);
		
			try {
			    if(customer.getcPassword() != null) {
			        customer.setcPassword(AES.decrypt(customer.getcPassword()));
			    }
			} catch (Exception e) {
			    model.addAttribute("res", "Error decrypting password");
			    return "CustomerReset";
			}

		 CustomerInsertDto updateDto = new  CustomerInsertDto();
		 
		 updateDto.setCustomerId(customer.getCustomerId());
		 updateDto.setcName(customer.getcName());
		 updateDto.setcPhone(customer.getcPhone());
		 updateDto.setcAddress(customer.getcAddress());
		 updateDto.setcEmail(customer.getcEmail());
		 updateDto.setcPassword(customer.getcPassword());
		
		model.addAttribute("updateDto", updateDto);
		model.addAttribute("getIdDto", getIdDto);
		model.addAttribute("res", "customer found successfully");		
		return "CustomerReset";
	}
	
	@PostMapping("/customerUpdate")
	public String customerUpdate(Model model,
			@Valid @ModelAttribute("updateDto") CustomerInsertDto updateDto,
			BindingResult result) {
		
		if(result.hasErrors()) {
			return "CustomerReset";
		}
		
		try{
			
			String encPassword =AES.encrypt(updateDto.getcPassword());
			updateDto.setcPassword(encPassword);
			
			String result1 = customerRepository.customerUpdate(updateDto);
			model.addAttribute("res", result1);
			model.addAttribute("updateDto", new CustomerInsertDto());
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("res", "Update failed.");
		    model.addAttribute("updateDto", updateDto);
		}
		model.addAttribute("getIdDto", new CustomerGetIdDto());	
		 return "CustomerReset";
	}
	
	@PostMapping("/customerDelete")
	public String customerDelete(Model model,
			@Valid @ModelAttribute("getIdDto") CustomerGetIdDto getIdDto,
			BindingResult result) {
		model.addAttribute("insertDto", new CustomerInsertDto());
		
		if(result.hasErrors()) {
			return "CustomerReset";
		}
		
		String result1= customerRepository.customerDelete(getIdDto.getCustomerId());
		model.addAttribute("res", result1);
		model.addAttribute("getIdDto", new CustomerGetIdDto());
		
		return "CustomerReset";
	}
	
}

package com.ISR.Poorna.Studio_Communication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.ISR.Poorna.Studio_Communication.dto.PaymentGetIdDto;
import com.ISR.Poorna.Studio_Communication.dto.PaymentInsertDto;
import com.ISR.Poorna.Studio_Communication.model.PaymentModel;
import com.ISR.Poorna.Studio_Communication.repository.PaymentRepository;

import jakarta.validation.Valid;

@Controller
public class PaymentController {
	
	@Autowired
	private PaymentRepository paymentRepository;
	
	
	@GetMapping("/payment")
	public String payment(Model model) {
		model.addAttribute("insertDto", new PaymentInsertDto());
		return "Payment";
	}
	
    @PostMapping("/paymentAdd")
	public String paymentAdd(Model model,
			@Valid @ModelAttribute("insertDto") PaymentInsertDto insertDto,
			BindingResult result) {
    	
    	if(result.hasErrors()) {
    		return "Payment";	
    	 }
		
    	String res = paymentRepository.paymentInsert(insertDto.getPaymentId(),
    			insertDto.getInvoiceId(),
    			insertDto.getPaidAmount(),
    			insertDto.getPaymentDate(),
    			insertDto.getPaymentMethod(),
    			insertDto.getStatus());
    	
    	model.addAttribute("res", res);
    	model.addAttribute("insertDto", new PaymentInsertDto());
		return "Payment";
	}
    
    @GetMapping("/paymentReset")
    public String paymentReset(Model model) {
    	model.addAttribute("getDto", new PaymentGetIdDto());
    	model.addAttribute("updateDto", new PaymentInsertDto());
    	model.addAttribute("deleteDto", new PaymentGetIdDto());   	
    	return "PaymentReset";
    }
   
    @PostMapping("/paymentSearch")
   public String paymentSearch(Model model,
		   @Valid @ModelAttribute("getDto") PaymentGetIdDto getDto,
		   BindingResult result, RedirectAttributes redirectAttributes ) {
    	
    	if(result.hasErrors()) {
    		model.addAttribute("updateDto", new PaymentInsertDto());
        	model.addAttribute("deleteDto", new PaymentGetIdDto());   
    		 return "PaymentReset";
    	}
    	
    	List<PaymentModel> payments = paymentRepository.paymentGetId(getDto.getPaymentId());
    	
    	   if(payments == null || payments.isEmpty()) {
    		   redirectAttributes.addFlashAttribute("res", "This id is not found");
    		   return "redirect:/paymentReset";
    	   }
    	   
    	   PaymentModel payment = payments.get(0);
    	   
    	   PaymentInsertDto updateDto = new PaymentInsertDto();
    	   updateDto.setPaymentId(payment.getPaymentId());
    	   updateDto.setInvoiceId(payment.getInvoiceId());
    	   updateDto.setPaidAmount(payment.getPaidAmount());
    	   updateDto.setPaymentDate(payment.getPaymentDate());
    	   updateDto.setPaymentMethod(payment.getPaymentMethod());
    	   updateDto.setStatus(payment.getStatus());
    	   
    	    model.addAttribute("updateDto", updateDto);
		    model.addAttribute("getDto", new PaymentGetIdDto());
		    model.addAttribute("deleteDto", new PaymentGetIdDto());
		    model.addAttribute("res", "Data loaded successfully");
	   return "PaymentReset";
   } 
    
    @PostMapping("/paymentUpdate")
    public String paymentUpdate(Model model,
    		@Valid @ModelAttribute("updateDto") PaymentInsertDto updateDto,
    		BindingResult result, RedirectAttributes redirectAttributes) {
    	
    	if(result.hasErrors()) {
    		model.addAttribute("getDto", new PaymentGetIdDto());
        	model.addAttribute("deleteDto", new PaymentGetIdDto());   
    		 return "PaymentReset";
    	}
    	
    	try {
    		String res= paymentRepository.paymentUpdate(updateDto);
    		redirectAttributes.addFlashAttribute("res", res);
    		redirectAttributes.addFlashAttribute("updateDto", new PaymentInsertDto());
    		 return "redirect:/paymentReset";
    	}
    	catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("res", "Update failed.");
			model.addAttribute("updateDto", updateDto);
		}
    	model.addAttribute("getDto", new PaymentGetIdDto());
    	model.addAttribute("deleteDto", new PaymentGetIdDto()); 	
    	return "PaymentReset";
    }
    @PostMapping("/paymentDelete")
    public String paymentDelete(Model model,
    		@Valid @ModelAttribute("deleteDto") PaymentGetIdDto deleteDto,
    		  BindingResult result, RedirectAttributes redirectAttributes ) {
    	
    	if(result.hasErrors()) {
    		model.addAttribute("getDto", new PaymentGetIdDto());   
    		model.addAttribute("updateDto", new PaymentInsertDto());
    		 return "PaymentReset";
    	}
    	
    	try {
    		String res = paymentRepository.paymentDelete(deleteDto.getPaymentId());
    		redirectAttributes.addFlashAttribute("res", res);
    		 return "redirect:/paymentReset";
    	}
    	catch(Exception e) {
			e.printStackTrace();
	        model.addAttribute("res", "Delete failed.");
	        model.addAttribute("getDto", new PaymentGetIdDto());
	        model.addAttribute("updateDto", new PaymentInsertDto());
	        model.addAttribute("deleteDto", deleteDto);
	        return "PaymentReset";
		}
    }
}




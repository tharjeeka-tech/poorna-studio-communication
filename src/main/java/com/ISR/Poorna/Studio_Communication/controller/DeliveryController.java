package com.ISR.Poorna.Studio_Communication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ISR.Poorna.Studio_Communication.dto.DeliveryGetIdDto;
import com.ISR.Poorna.Studio_Communication.dto.DeliveryInsertDto;
import com.ISR.Poorna.Studio_Communication.dto.DeliveryUpdateDto;
import com.ISR.Poorna.Studio_Communication.model.DeliveryModel;
import com.ISR.Poorna.Studio_Communication.repository.DeliveryRepository;

import jakarta.validation.Valid;

@Controller
public class DeliveryController {
	
	@Autowired
	private DeliveryRepository deliveryRepository;

	@GetMapping("/delivery")
	public String delivery(Model model) {
		model.addAttribute("insertDto", new DeliveryInsertDto());
		return "Delivery";
	}

	@PostMapping("/deliveryAdd")
	public String deliveryAdd(Model model,
			@Valid @ModelAttribute("insertDto") DeliveryInsertDto insertDto,
			BindingResult result ) {
		
		if(result.hasErrors()) {
			return "Delivery";
		}
		 
		 String res = deliveryRepository.deliveryInsert(insertDto.getPaymentId(),
				 insertDto.getCustomerId(),
				 insertDto.getDeliveryAddress(), 
				 insertDto.getDeliveryMethod(),
				 insertDto.getDeliveryStatus(),
				 insertDto.getDate(), 
				 insertDto.getRemark());
		 
		model.addAttribute("res", res);
		model.addAttribute("insertDto", new DeliveryInsertDto());
		return "Delivery";
	}
	
	@GetMapping("/deliveryReset")
	public String deliveryReset(Model model) {
		model.addAttribute("getIdDto", new DeliveryGetIdDto());
		model.addAttribute("updateDto", new DeliveryUpdateDto());
		return "DeliveryReset";
	}
	
	@PostMapping("/deliverySearch")
	public String deliverySearch(Model model,
			@Valid @ModelAttribute("getIdDto") DeliveryGetIdDto getIdDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new DeliveryUpdateDto());
			return "DeliveryReset";
		}
		
		try {
			List<DeliveryModel> deliveries = deliveryRepository.deliveryGetId(getIdDto.getDeliveryId());
			  if(deliveries == null || deliveries.isEmpty()) {
				  redirectAttributes.addFlashAttribute("res", "This id is not found");
				  return "redirect:/deliveryReset";
			  }
			
			  DeliveryModel delivery = deliveries.get(0);
			  DeliveryUpdateDto updateDto = new DeliveryUpdateDto();
			  
			  updateDto.setDeliveryId(delivery.getDeliveryId());
			  updateDto.setPaymentId(delivery.getPaymentId());
			  updateDto.setCustomerId(delivery.getCustomerId());
			  updateDto.setDeliveryAddress(delivery.getDeliveryAddress());
			  updateDto.setDeliveryMethod(delivery.getDeliveryMethod());
			  updateDto.setDeliveryStatus(delivery.getDeliveryStatus());
			  updateDto.setDate(delivery.getDate());
			  updateDto.setTrackingNo(delivery.getTrackingNo());
			  updateDto.setRemark(delivery.getRemark());
			  
			  model.addAttribute("updateDto", updateDto);
			  model.addAttribute("getIdDto", getIdDto);
			  model.addAttribute("res", "Delivery found successfully.");
			  
			return "DeliveryReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("res", "Search failed.");
			model.addAttribute("getIdDto", new DeliveryGetIdDto());
			model.addAttribute("updateDto", new DeliveryUpdateDto());
			return "DeliveryReset";
		}		
	}
	
	@PostMapping("/deliveryUpdate")
	public String deliveryUpdate(Model model,
			@Valid @ModelAttribute("updateDto") DeliveryUpdateDto updateDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("getIdDto", new DeliveryGetIdDto());
			return "DeliveryReset";	
		}
		
		try {
			String res = deliveryRepository.deliveryUpdate(updateDto);
			redirectAttributes.addFlashAttribute("res", res);
			  return "redirect:/deliveryReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("res", "Update failed.");
			model.addAttribute("getIdDto", new DeliveryGetIdDto());
			model.addAttribute("updateDto", new DeliveryUpdateDto());
			return "DeliveryReset";
		}
	}
	
	@PostMapping("/deliveryDelete")
	public String deliveryDelete(Model model,
	        @RequestParam("deliveryId") String deliveryId,
	        RedirectAttributes redirectAttributes) {

	    try {
	        String res = deliveryRepository.deliveryDelete(deliveryId);
	        redirectAttributes.addFlashAttribute("res", res);
	        return "redirect:/deliveryReset";

	    } catch (Exception e) {
	        e.printStackTrace();
	        model.addAttribute("res", "Failed to delete.");
	        return "DeliveryReset";
	    }
	}
	
}






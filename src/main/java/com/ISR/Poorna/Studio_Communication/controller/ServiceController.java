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
import com.ISR.Poorna.Studio_Communication.dto.ServiceGetIdDto;
import com.ISR.Poorna.Studio_Communication.dto.ServiceInsertDto;
import com.ISR.Poorna.Studio_Communication.model.ServiceModel;
import com.ISR.Poorna.Studio_Communication.repository.ServiceRepository;

import jakarta.validation.Valid;

@Controller
public class ServiceController {

	@Autowired
	private ServiceRepository serviceRepository;

	@GetMapping("/services")
	public String services(Model model) {
		model.addAttribute("insertDto", new ServiceInsertDto());
		model.addAttribute("getDto", new ServiceGetIdDto());
		
		return "Services";
	}

	@PostMapping("/serviceAdd")
	public String serviceAdd(Model model,
	        @Valid @ModelAttribute("insertDto") ServiceInsertDto insertDto,
	        BindingResult result,
	        RedirectAttributes redirectAttributes) {

	    if (result.hasErrors()) {
	        return "Services";
	    }

	    String res = serviceRepository.serviceInsert(
	            insertDto.getServiceId(),
	            insertDto.getsName(),
	            insertDto.getsPrice(),
	            insertDto.getsDescription(),
	            insertDto.getsStatus());

	    redirectAttributes.addFlashAttribute("res", res);
	    redirectAttributes.addFlashAttribute("insertDto", new ServiceInsertDto());

	    return "redirect:/services";
	}

	@PostMapping("/serviceSearch")
	public String serviceSearch(Model model, @Valid @ModelAttribute("getDto") ServiceGetIdDto getDto,
			BindingResult result,  RedirectAttributes redirectAttributes) {
		
		if (result.hasErrors()) {
			model.addAttribute("insertDto", new ServiceInsertDto());
			model.addAttribute("getDto", new ServiceGetIdDto());
			return "Services";
		}

		try {
			List<ServiceModel> services = serviceRepository.serviceGetId(getDto.getServiceId());
			if (services==null || services.isEmpty()) {
				  redirectAttributes.addFlashAttribute("res", "This id is not found");
				  return "redirect:/services";
			}
	
			ServiceModel service = services.get(0);
	
			ServiceInsertDto insertDto = new ServiceInsertDto();
			insertDto.setServiceId(service.getServiceId());
			insertDto.setsName(service.getsName());
			insertDto.setsPrice(service.getsPrice());
			insertDto.setsDescription(service.getsDescription());
			insertDto.setsStatus(service.getsStatus());
	
			model.addAttribute("insertDto", insertDto);
			model.addAttribute("getDto", getDto);
			model.addAttribute("res", "Service found successfully.");
			return "Services";
		}catch (Exception e) {
	        e.printStackTrace();
	        model.addAttribute("insertDto", new ServiceInsertDto());
	        model.addAttribute("getDto", new ServiceGetIdDto());
	        model.addAttribute("res", "Search failed.");
	        return "Services";
	    }
	}

	@PostMapping("/serviceUpdate")
	public String serviceUpdate(Model model, @Valid @ModelAttribute("insertDto") ServiceInsertDto insertDto,
			BindingResult result,RedirectAttributes redirectAttributes) {

		if (result.hasErrors()) {
			model.addAttribute("getDto", new ServiceGetIdDto());
			return "Services";
		}

		 try {
		        String res = serviceRepository.serviceUpdate(insertDto);
		        redirectAttributes.addFlashAttribute("res", res);
		        return "redirect:/services";

		    } catch (Exception e) {
		        e.printStackTrace();
		        model.addAttribute("res", "Update failed.");
		        model.addAttribute("insertDto", insertDto);
		        model.addAttribute("getDto", new ServiceGetIdDto());
		        return "Services";
		    }
	}

	
	  @PostMapping("/serviceDelete") 
	  public String serviceDelete(Model model,	 
	        @Valid @ModelAttribute("getDto") ServiceGetIdDto getDto,
	        BindingResult result,  RedirectAttributes redirectAttributes) {
		  
	  if(result.hasErrors())  {  
		  model.addAttribute("insertDto", new ServiceInsertDto());
		  return "Services"; }
	  
	  
	  try {
		  String res = serviceRepository.serviceDelete(getDto.getServiceId());
		  redirectAttributes.addFlashAttribute("res", res);
		  model.addAttribute("getDto", new ServiceGetIdDto());
		  return "redirect:/services";
	  }
	  catch(Exception e) {
			e.printStackTrace();
	        model.addAttribute("res", "Delete failed.");
	        model.addAttribute("insertDto", new ServiceInsertDto());
	        return "Services";
		}
	
	  }
	 

}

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
import com.ISR.Poorna.Studio_Communication.dto.BookingGetIdDto;
import com.ISR.Poorna.Studio_Communication.dto.BookingInsertDto;
import com.ISR.Poorna.Studio_Communication.model.BookingModel;
import com.ISR.Poorna.Studio_Communication.model.ServiceModel;
import com.ISR.Poorna.Studio_Communication.repository.BookingRepository;
import com.ISR.Poorna.Studio_Communication.repository.ServiceRepository;

import jakarta.validation.Valid;

@Controller
public class BookingController {
	
	@Autowired
	private BookingRepository bookingRepository;
	
	@Autowired
	private ServiceRepository serviceRepository;
	

	
	 @ModelAttribute("serviceList")
	    public List<ServiceModel> populateServices() {
	        return serviceRepository.getAllServices();
	    }

	@GetMapping("/booking")
	public String bookingNow(Model  model) {
		model.addAttribute("insertDto", new BookingInsertDto());
		return "BookingNow";
	}
	
	@PostMapping("/bookingAdd")
	public String bookinAdd(Model model,
			@Valid @ModelAttribute("insertDto") BookingInsertDto insertDto,
			BindingResult result) {
		
		if(result.hasErrors()) {
		  return "BookingNow";
		}
		
		String res= bookingRepository.bookingInsert(insertDto.getBookingId(),
													insertDto.getCustomerId(),
													insertDto.getServiceId(),
													insertDto.getBookingDate(),
													insertDto.getEventDate(),
													insertDto.getBookingStatus());
		
		model.addAttribute("res", res);
		model.addAttribute("insertDto", new BookingInsertDto());		
		return "BookingNow";
	}
	
	@GetMapping("/bookingReset")
	public String BookingReset(Model model) {
		model.addAttribute("updateDto", new BookingInsertDto());
		model.addAttribute("getIdDto", new BookingGetIdDto());
		
		return "BookingReset";
	}

	@PostMapping("/searchBooking")
	public String searchBooking(Model model,
			@Valid @ModelAttribute("getIdDto") BookingGetIdDto getIdDto,
			BindingResult result,RedirectAttributes redirectAttributes) {
	
		if(result.hasErrors()) {
			model.addAttribute("updateDto", new BookingInsertDto());
			model.addAttribute("getIdDto", new BookingGetIdDto());
			return "BookingReset";
		}
		try {	
			List<BookingModel> bookings = bookingRepository.bookingGetId(getIdDto.getBookingId());
			   if(bookings==null || bookings.isEmpty()) {
				   redirectAttributes.addFlashAttribute("res", "This id is not found");
					  return "redirect:/bookingReset";
			   }
			   
			  BookingModel booking = bookings.get(0); 
			  
			  BookingInsertDto updateDto = new BookingInsertDto();
			  updateDto.setBookingId(booking.getBookingId());
			  updateDto.setCustomerId(booking.getCustomerId());
			  updateDto.setServiceId(booking.getServiceId());
			  updateDto.setBookingDate(booking.getBookingDate());
			  updateDto.setEventDate(booking.getEventDate());
			  updateDto.setBookingStatus(booking.getBookingStatus());
		
				model.addAttribute("updateDto", updateDto);
				model.addAttribute("getIdDto", getIdDto);
				model.addAttribute("res", "Your booking was found successfully.");
			return "BookingReset";
		}
		catch (Exception e) {
	        e.printStackTrace();
	        model.addAttribute("updateDto", new BookingInsertDto());
			model.addAttribute("getIdDto", new BookingGetIdDto());
	        model.addAttribute("res", "Search failed.");
	    	return "BookingReset";
	    }
	}
	
	@PostMapping("/bookingUpdate")
	public String bookingUpdate(Model model,
			@Valid @ModelAttribute("updateDto") BookingInsertDto updateDto,
			BindingResult result,RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			model.addAttribute("getIdDto", new BookingGetIdDto());
			return "BookingReset";
		}
		try {
			String res = bookingRepository.bookingUpdate(updateDto);
			redirectAttributes.addFlashAttribute("res", res);
	        return "redirect:/bookingReset";
		}
		catch (Exception e) {
	        e.printStackTrace();
	        model.addAttribute("res", "Update failed.");
	        model.addAttribute("updateDto", updateDto);
	        model.addAttribute("getIdDto", new BookingGetIdDto());
	        return "BookingReset";
	    }
	}
	
	@PostMapping("/bookingDelete")
	public String bookingDelete(Model model,
			@Valid @ModelAttribute("getIdDto") BookingGetIdDto getIdDto,
			BindingResult result,RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
		    model.addAttribute("updateDto", new BookingInsertDto());
			return "BookingReset";
		  }
		try {
			 String res= bookingRepository.bookingDelete(getIdDto.getBookingId());
			 redirectAttributes.addFlashAttribute("res", res);
			 return "redirect:/bookingReset";
		}
		catch(Exception e) {
			e.printStackTrace();
	        model.addAttribute("res", "Delete failed.");
	        model.addAttribute("updateDto", new BookingInsertDto());
	        return "BookingReset";
		}
	
	}
	

	
	
	/* =========booking summery========== */
	
	@GetMapping("/customerMyBooking")
	public String customerMyBooking(Model model) {

		return "MyBooking";
	}
	
	
}

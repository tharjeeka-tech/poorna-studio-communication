package com.ISR.Poorna.Studio_Communication.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	//http://localhost:8080/
	
	@GetMapping("/")
	public String WelcomeHome() {

		return "WelcomeHome";
	}
	@GetMapping("/Home")
	public String Home() {

		return "Home";
	}

}

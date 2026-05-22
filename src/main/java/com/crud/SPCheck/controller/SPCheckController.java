package com.crud.SPCheck.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SPCheckController {
	
	@GetMapping("/check")
	public String check() {
		return "Spring Boot Check Application";
	}

}

package com.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/devops/api")
public class Controller {
	@GetMapping("/get")
	public String getAll() {
		return "Raj";
	}
	

}

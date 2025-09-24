package com.example;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1")
@RestController
public class JenkinController {
public String Show() {
	return "welcome to jenkin pipeline";
	
}
}

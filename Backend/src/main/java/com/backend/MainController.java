package com.backend;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

	@CrossOrigin(origins = "*")
	@GetMapping
	public ResponseEntity<?> home() {
		
		return ResponseEntity
				.status(HttpStatus.OK).body("The Backned app for VM Assignment is running!!!");
	}
}

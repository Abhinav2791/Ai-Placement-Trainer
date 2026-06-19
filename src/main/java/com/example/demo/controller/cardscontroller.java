package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.cards;
import com.example.demo.models.navbar;
import com.example.demo.services.cardsservices;

@RestController
@RequestMapping("/api/v1")
public class cardscontroller {
	@Autowired
	cardsservices service;

	@PostMapping("/adds")
	public String adding(cards c) {
		return service.adding(c);
	}

	@GetMapping("/gets")
	public List<cards> getall() {
		return service.getall();
	}
}

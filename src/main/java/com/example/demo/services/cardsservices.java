package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.cards;
import com.example.demo.repository.cardsrepository;

@Service
public class cardsservices {
	@Autowired
	cardsrepository repo;

	public String adding(cards c) {
		repo.save(c);
		return "succesfully added";
	}

	public List<cards> getall() {
		return (List<cards>) repo.findAll();
	}
}

package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.navbar;
import com.example.demo.repository.navbarrepository;

@Service
public class navbarservices {
	@Autowired
	navbarrepository repo;

	public String adding(navbar n) {
		repo.save(n);
		return "succesfully added";
	}

	public List<navbar> getall() {
		return (List<navbar>) repo.findAll();
	}
}

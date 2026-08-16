package com.klu.cartapplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/carts")
public class CartController {
	@Autowired
	CartService cs;

	@PostMapping("/insert")
	public void insert(@RequestBody Cart c) {
		cs.insert(c);
	}
	
	
		
	}

package com.klu.cartapplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class CartService {

	@Autowired
	CartRepo cr;
	
public void insert( Cart c) {
		cr.save(c);
		
	}
}

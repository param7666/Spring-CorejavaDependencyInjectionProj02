package com.nt.sbeans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("std")
public class WishMessageGenerator {

	private LocalDate dt;

	@Autowired
	public void setLocalDate(LocalDate dt) {
		this.dt=dt;
	}
	
	public void generate() {
		System.out.println(dt);
	}
	
}

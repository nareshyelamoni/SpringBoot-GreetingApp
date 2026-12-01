package com.naresh.service;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GreetingService implements IGreetingService {
	@Autowired
	private LocalTime time;

	@Override
	public String greatingWishes(String name) {
		int hours=time.getHour();
		if(hours < 12) {
			return "Good Moring "+name;
		}else if (hours < 16) {
			return "Good Afternoon "+name;
		}else if (hours < 20) {
			return "Good Evening "+name;
		}else {
			return "Good Night "+name;
		}
	}

}

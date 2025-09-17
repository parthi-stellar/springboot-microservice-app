package com.webteckers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class HomePage {

	@Autowired
	RestTemplate restTemplate;
	
	@GetMapping("/home")
	public String baseMethod()
	{
		String str = restTemplate.getForObject("http://localhost:8082/products", String.class);
		return str;
	}
	
	@GetMapping("/eurekaHome")
	public String eurekaHome()
	{
		String str = restTemplate.getForObject("http://WEBTECKERS-MICROSERVICE-PRODUCTS/products", String.class);
		return str;
	}
}

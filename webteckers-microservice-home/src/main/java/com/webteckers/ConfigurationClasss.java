package com.webteckers;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@Configuration
public class ConfigurationClasss {

	@Bean
	@LoadBalanced
	RestTemplate restTemplate()
	{
		RestTemplate restTemplate = new RestTemplate();
		
		return restTemplate;
	}
	
}

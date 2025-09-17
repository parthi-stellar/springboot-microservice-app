package com.webteckers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductsPage {
	@GetMapping("products")
	public String products()
	{
		return "products";
	}
}

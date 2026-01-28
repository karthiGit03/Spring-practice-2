package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Product;
import com.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	@RequestMapping("/getall")
	public List<Product> getProducts() {
		return service.getProducts();
	}
	
	@RequestMapping("/{id}")
	public Product getProductById(@PathVariable int id) {
		return service.getProductById(id);
	}
	//test
	@RequestMapping("/addProduct")
	public void addProduct(@RequestBody Product product) {
		service.addProduct(product);
	}
}

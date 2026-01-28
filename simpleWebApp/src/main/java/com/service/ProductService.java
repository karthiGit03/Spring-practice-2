package com.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.entity.Product;

@Service
public class ProductService {
	
	List<Product> products=new ArrayList<>(Arrays.asList(
			new Product(301,"Samsung",50000),
			new Product(302,"canon", 40000)));
	
	public List<Product> getProducts() {
		return products;
	}
	
	public Product getProductById(int id) {
		for(Product it: products) {
			if(it.getProdId()==id) return it;
		}
		return null;
	}
	
	public void addProduct(Product prod) {
		products.add(prod);
	}
}

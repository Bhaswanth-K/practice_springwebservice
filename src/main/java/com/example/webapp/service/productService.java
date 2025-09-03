package com.example.webapp.service;

import java.util.*;
import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import com.example.webapp.exception.ProductNotFoundException;
import com.example.webapp.model.product;

@Service
public class productService {
	
	List<product> products = new ArrayList<product>(Arrays.asList(
			new product(101,"laptop",1520),
			new product(102,"mobile",990),
			new product(103,"tab",650)
			));
	
//	public void addProduct(product prd) {
//		products.add(prd);
//	}
	
	public void addProduct(product prd) throws BadRequestException {
		if(prd.productPrice()<0) {
			throw new BadRequestException("product price cannot be zero");
		}
	}

	public void deleteProduct(int prodId) {
	    products.removeIf(p -> p.productId() == prodId);
	}

	
	public List<product> getProducts(){
		return products;
	}
	public product getProductId(int prdId) {
		return products.stream().filter(product->product.productId()==prdId).findFirst()
				.orElseThrow(()->new ProductNotFoundException("product with requested product id not found"));
	}
	
	

}

package com.example.webapp.controller;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.webapp.SpringWebServiceApplication;
import com.example.webapp.model.product;
import com.example.webapp.service.productService;

@RestController
public class productController {

    private final SpringWebServiceApplication springWebServiceApplication;
	
	@Autowired
	productService productService;

    productController(SpringWebServiceApplication springWebServiceApplication) {
        this.springWebServiceApplication = springWebServiceApplication;
    }
	
	@GetMapping("/products")
	public List<product> getProducts(){
		return productService.getProducts();
		}
	
	@RequestMapping("products/{prodId}")
	public product getProductById(@PathVariable("prodId") int prodId) {
		return productService.getProductId(prodId);
	}
	
	@PostMapping("/setproducts")
	public void addProduct(@RequestBody product prd) throws BadRequestException {
			productService.addProduct(prd);
		
	}
	
	@DeleteMapping("delete/{prodId}")
	public void deleteProduct(@PathVariable("prodId") int prodId) {
		productService.deleteProduct(prodId);
	}
	

}

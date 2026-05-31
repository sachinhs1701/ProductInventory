package com.backend.productInventory.controller;

import java.lang.StackWalker.Option;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.productInventory.entity.Product;
import com.backend.productInventory.entity.ResponseStructure;
import com.backend.productInventory.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	private ProductService service;

	@PostMapping("/create")
	public ResponseEntity<ResponseStructure<Product>> createProduct(@RequestBody Product product)
	{
		return service.createProduct(product);
	}
	
	@GetMapping("/getall")
	public ResponseEntity<ResponseStructure<List<Product>>> getallProduct()
	{
		return service.getallProduct(); 
	}
	
	@GetMapping("/getbyid/{id}")
	public ResponseEntity<ResponseStructure<Optional<Product>>> getproductbyid(@PathVariable long id)
	{
		return service.getProductbyId(id);
	}
	
	@PostMapping("/update")
	public ResponseEntity<ResponseStructure<Product>> updateproduct(@RequestBody Product p1)
	{
		return service.updateproduct(p1);
	}
	
	@GetMapping("/deleteproduct/{id}")
	public ResponseEntity<ResponseStructure<Product>> deleteproductbyid(@PathVariable long id)
	{
		return service.deletteprodut(id);
	}
	
}

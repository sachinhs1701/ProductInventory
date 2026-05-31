package com.backend.productInventory.exeception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.backend.productInventory.entity.ResponseStructure;

@ControllerAdvice
public class ProductExeceptionHandler {
	@ExceptionHandler (ProductNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handlePNFE(ProductNotFoundException exeception)
	{
		ResponseStructure<String> struct=new ResponseStructure<>();
		
		struct.setMessage(exeception.getMessage());
		struct.setStatuscode(HttpStatus.NOT_FOUND.value());
		struct.setData("Product Not Found");
		
		return new ResponseEntity<ResponseStructure<String>>(struct,HttpStatus.NOT_FOUND);
	}
}

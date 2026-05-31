package com.backend.productInventory.service;

import java.util.List;
import java.util.Optional;

import org.hibernate.cache.spi.entry.StructuredCacheEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.backend.productInventory.dao.ProductDao;
import com.backend.productInventory.entity.Product;
import com.backend.productInventory.entity.ResponseStructure;
import com.backend.productInventory.exeception.ProductNotFoundException;

@Service
public class ProductService {

	@Autowired
	private ProductDao dao;
	
	public ResponseEntity<ResponseStructure<Product>> createProduct(Product product)
	{
		ResponseStructure<Product> structure =new ResponseStructure<>();
		structure.setData(dao.createProduct(product));
		structure.setMessage("product saved sucessfully");
		structure.setStatuscode(HttpStatus.CREATED.value());
		return new ResponseEntity<ResponseStructure<Product>>(structure,HttpStatus.CREATED);
		
	}
	
	public ResponseEntity<ResponseStructure<List<Product>>> getallProduct()
	{
		ResponseStructure<List<Product>> structure =new ResponseStructure<>();
		List<Product> productList= dao.getallProduct();
		if(productList.size()>0)
		{
			structure.setMessage("Product found");
			structure.setData(productList);
			structure.setStatuscode(HttpStatus.OK.value());
			return new ResponseEntity<ResponseStructure<List<Product>>>(structure,HttpStatus.OK);
		}
		
		throw new ProductNotFoundException("Product Not Found");
	}
	
	public ResponseEntity<ResponseStructure<Optional<Product>>> getProductbyId(Long id)
	{
		ResponseStructure<Optional<Product>> structure= new ResponseStructure();
	    Optional<Product> product=dao.getproductbyid(id);
	    if(product.isPresent())
	    {
	    	structure.setMessage("Product found");
	    	structure.setData(product);
	    	structure.setStatuscode(HttpStatus.OK.value());
	    	return new ResponseEntity<ResponseStructure<Optional<Product>>> (structure,HttpStatus.OK);
	    }
	     throw new ProductNotFoundException("Product Not Found For the id"+id);
	}
	
	public ResponseEntity<ResponseStructure<Product>> updateproduct(Product pro)
	{
		Optional<Product> product=dao.getproductbyid(pro.getId());
		ResponseStructure<Product> structure=new ResponseStructure();
		if(product.isPresent())
		{
			
			Product p1=product.get();
			p1.setName(pro.getName());
			p1.setCategory(pro.getCategory());
			p1.setQuantity(pro.getQuantity());
			p1.setPrice(pro.getPrice());
			p1.setStatus(pro.getStatus());
			
			Product pro1=dao.updateProduct(p1);
			
			structure.setMessage("product Updated Sucessfully");
			structure.setData(pro1);
			structure.setStatuscode(HttpStatus.OK.value());
              
			return new ResponseEntity<ResponseStructure<Product>> (structure,HttpStatus.OK);
			
		}
		
		throw new ProductNotFoundException("product found for the id-"+pro.getId());
	}
	
	public ResponseEntity<ResponseStructure<Product>> deletteprodut(long id)
	{
		ResponseStructure<Product> structure =new ResponseStructure<>();
		if(dao.deleteProductbyid(id))
		{
		   structure.setData(null);
		   structure.setMessage("product with "+id+" sucessfully deleted");
		   structure.setStatuscode(HttpStatus.OK.value());
		   return new ResponseEntity<ResponseStructure<Product>>(structure,HttpStatus.OK);
		}
		
		throw new ProductNotFoundException("unable to delete the product with id="+id);
	}
	
}

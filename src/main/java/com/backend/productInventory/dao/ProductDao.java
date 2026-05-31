package com.backend.productInventory.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.backend.productInventory.entity.Product;
import com.backend.productInventory.repository.ProductRepository;

@Repository
public class ProductDao {

	@Autowired
	private ProductRepository repository;
	//add product
	public  Product createProduct(Product product)
	{
		return repository.save(product);
	}
	//update product
	public Product updateProduct(Product pro)
	{
		return repository.save(pro);
	}
	
	//delet product
	public boolean deleteProductbyid(long id)
	{
		Optional<Product> prod=getproductbyid(id);
		if(prod.isPresent())
		{
			repository.delete(prod.get());
			return true;
		}
		return false;
		
	}
	//getall product
	public List<Product> getallProduct()
	{
		return repository.findAll();
	}
	
	//getbyid Product
	public Optional<Product> getproductbyid(long id)
	{
		return repository.findById(id);
	}
}

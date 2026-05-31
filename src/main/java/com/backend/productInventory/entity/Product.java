package com.backend.productInventory.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
public class Product {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private long id;
	@Column(nullable=false)
	private String name;
	@Column(nullable=false)
	private String category;
	@Column(nullable=false)
	private int quantity;
	@Column(nullable=false)
	private double price;
	@Column(nullable=false)
	private String status;
	@Column(nullable=false)
	LocalDateTime createdAt;
	@Column(nullable=false)
	LocalDateTime modifiedAt;

	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getModifiedAt() {
		return modifiedAt;
	}

	public void setModifiedAt(LocalDateTime modifiedAt) {
		this.modifiedAt = modifiedAt;
	}
	
	@PrePersist
	protected void onCreate() {
		this.createdAt=LocalDateTime.now();
		this.modifiedAt=LocalDateTime.now();
	}
	
	@PreUpdate
	protected void onUpdate()
	{
		this.modifiedAt=LocalDateTime.now();
	}
	
}

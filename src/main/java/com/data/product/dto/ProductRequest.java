package com.data.product.dto;

public class ProductRequest {

	private String productname;

	private String description;

	private Double price;

	public ProductRequest() {
		super();
	}

	public ProductRequest(String productname, String description, Double price) {
		super();
		this.productname = productname;
		this.description = description;
		this.price = price;
	}

	public String getProductname() {
		return productname;
	}

	public void setProductname(String productname) {
		this.productname = productname;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

}

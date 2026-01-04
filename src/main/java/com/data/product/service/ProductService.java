package com.data.product.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.product.dto.ProductRequest;
import com.data.product.model.Product;
import com.data.product.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productrepo;
	
	public Product createProduct(ProductRequest request) {
		
		Product product = Product.builder()
				.productname(request.getProductname())
				.price(request.getPrice())
				.description(request.getDescription())
				.build();
		
		Product data=productrepo.save(product);
		
		return data;
	}

	public List<Product> getProduct() {
		return productrepo.findAll();
	}

	public Optional<Product> getByID(String id) {
		
		return productrepo.findById(id);
	}

	public void delete(String id) {
		productrepo.deleteById(id);
		
	}

	
	public Product update(String id, ProductRequest request) {
	
		Optional<Product> existingProduct=productrepo.findById(id);
		
		if (existingProduct.isPresent()) {
		Product product=	existingProduct.get();
		
		product.setProductname(request.getProductname());
		product.setDescription(request.getDescription());
		product.setPrice(request.getPrice());
		
		return productrepo.save(product);
		
		}
		return null;
		
		
}
	
	
	
	
	
}


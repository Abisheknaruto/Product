package com.data.product.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.product.dto.ProductRequest;
import com.data.product.model.Product;
import com.data.product.service.ProductService;

@RestController
@RequestMapping("/api/product")
public class ProductController {

	@Autowired
	private ProductService productService;

	@PostMapping("/create")
	public ResponseEntity<Product> newProduct(@RequestBody ProductRequest request) {
		Product product = productService.createProduct(request);

		return ResponseEntity.status(201).body(product);
	}

	@GetMapping("/products")
	public ResponseEntity<List<Product>> getAllProduct() {
		List<Product> product = productService.getProduct();

		return ResponseEntity.ok(product);

	}

	@GetMapping("/{id}")
	public ResponseEntity<Optional<Product>> getById(@PathVariable String id) {
		Optional<Product> product = productService.getByID(id);
		return ResponseEntity.ok(product);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteById(@PathVariable String id){
		boolean product=productService.getByID(id) != null;
		if(product) {
			productService.delete(id);
			return ResponseEntity.ok("delete sucessfully");
			
		}
		else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product not found with id: " + id);
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<Product> updateProduct(@RequestBody ProductRequest request, @PathVariable String id){
		
		
		try {
			Product product= productService.update(id, request);
			
			return ResponseEntity.status(HttpStatus.ACCEPTED).body(product);
		}
		
		catch(Exception e){
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}		
	}
}

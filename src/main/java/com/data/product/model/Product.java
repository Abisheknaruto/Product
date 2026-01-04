package com.data.product.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;



@Document(collection = "Pro")
public class Product {

	@Id
	private String id;

	public String productname;

	public Double price;

	public String description;

	public String getId() {
		return id;
	}

	public Product(String id, String productname, Double price, String description) {
		super();
		this.id = id;
		this.productname = productname;
		this.price = price;
		this.description = description;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getProductname() {
		return productname;
	}

	public void setProductname(String productname) {
		this.productname = productname;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
    // --- Builder Pattern ---
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String id;
        private String productname;
        private Double price;
        private String description;

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder productname(String productname) {
            this.productname = productname;
            return this;
        }

        public Builder price(Double price) {
            this.price = price;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Product build() {
            return new Product(id, productname, price, description);
        }
    }

}

package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import com.example.demo.Entity.Product;

public interface ProductService {

	String saveProduct(Product product);

	String updateProduct(Product product);

	String deleteProduct(Long id);

	Product getProductById(Long id);

	List<Product> getAllProducts();

}

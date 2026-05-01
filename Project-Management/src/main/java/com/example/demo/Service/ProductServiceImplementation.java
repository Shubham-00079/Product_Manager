package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Product;
import com.example.demo.Repository.ProductRepo;

@Service
class ProductServiceImplementation implements ProductService{
ProductRepo pr;
	public ProductServiceImplementation(ProductRepo pr) {
	super();
	this.pr = pr;
}


	@Override
	public String saveProduct(Product product) {
		// TODO Auto-generated method stub
		pr.save(product);
		return "Product added Sucessfully";
	}

	@Override
	public String updateProduct(Product product) {
		// TODO Auto-generated method stub
		pr.save(product);
		return "Product updated Sucessfully";
	}

	@Override
	public String deleteProduct(Long id) {
		// TODO Auto-generated method stub
		pr.deleteById(id);
		return "Product deleted sucessfully";
	}

	@Override
	public Product getProductById(Long id) {
		// TODO Auto-generated method stub
		return pr.findById(id).get();
	}

	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return pr.findAll();
	}

}

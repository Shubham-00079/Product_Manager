package com.example.demo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Product;
import com.example.demo.Service.ProductService;

@RestController
public class ProductController {

	ProductService ps;
	public ProductController(ProductService ps) {
		super();
		this.ps = ps;
	}

	@PostMapping("/add")
	public String addProd(@RequestBody Product prod) {
		
		return ps.saveProduct(prod);
	}

@PutMapping("/update")
	public String updateProd(@RequestBody Product prod) {
		// TODO Auto-generated method stub
		return ps.updateProduct(prod);
	}
@DeleteMapping("/delete{id}")
	public void delete(@PathVariable Long id) {
		// TODO Auto-generated method stub
		ps.deleteProduct(id);
	}
@GetMapping("/view{pid}")
	public Product view(@PathVariable Long pid) {
		// TODO Auto-generated method stub
		return ps.getProductById(pid);
	}

	@GetMapping("/viewAll")
	public List<Product> viewAll() {
		// TODO Auto-generated method stub
		return ps.getAllProducts();
	}

}

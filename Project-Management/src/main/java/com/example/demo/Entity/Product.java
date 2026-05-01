package com.example.demo.Entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Product {
	@Id
	 @GeneratedValue(strategy = GenerationType.AUTO)
private Long pid;
	@Column(nullable = false)
private String name;
	@Column(nullable = false)
private String description;
	@Column(nullable = false)
private double price;
@Column
private String photoUrl;
public Product(Long pid, String name, String description, double price, String photoUrl) {
	super();
	this.pid = pid;
	this.name = name;
	this.description = description;
	this.price = price;
	this.photoUrl = photoUrl;
}
public Product() {
	super();
	// TODO Auto-generated constructor stub
}
public Long getPid() {
	return pid;
}
public void setPid(Long pid) {
	this.pid = pid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public String getPhotoUrl() {
	return photoUrl;
}
public void setPhotoUrl(String photoUrl) {
	this.photoUrl = photoUrl;
}
@Override
public String toString() {
	return "Product [pid=" + pid + ", name=" + name + ", description=" + description + ", price=" + price
			+ ", photoUrl=" + photoUrl + "]";
}
}

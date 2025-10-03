package com.app.bean;

public class OrderService {
	private Customer customer;
	private Product product;
	public OrderService(Customer customer, Product product) {
		super();
		this.customer = customer;
		this.product = product;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public void order() {
		System.out.println(customer.getCname()+" sir bought "+product.getPname());
	}
	
}

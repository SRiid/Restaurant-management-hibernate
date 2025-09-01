package model;

import java.time.LocalDate;

import java.util.List;

import jakarta.persistence.*;

@Entity

@jakarta.persistence.Table(name="orders")
public class Order {

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", date=" + date + "]";
	}
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int orderId;
	private LocalDate date;
	
    @OneToMany(mappedBy = "order")
    private List<OrderItem> orderItems;

	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;
	
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public Order(LocalDate date,  Customer customer) {
		super();
		this.date = date;
		this.customer = customer;
	}
	public Order() {
		super();
	}
	
	
}

package model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class OrderItem {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int orderItemId;
	
	private int quantity;
	
	@ManyToOne
	@JoinColumn(name = "order_id", nullable = false)
	private Order order;

	public int getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public MenuItem getMenuItem() {
		return menuItem;
	}

	public void setMenuItem(MenuItem menuItem) {
		this.menuItem = menuItem;
	}

	@ManyToOne
	@JoinColumn(name = "item_id")
	private MenuItem menuItem;

	public OrderItem( int quantity, Order order, MenuItem menuItem) {
		super();
		
		this.quantity = quantity;
		this.order = order;
		this.menuItem = menuItem;
	}

	public OrderItem() {
		super();
	}

	@Override
	public String toString() {
		return "OrderItem [orderItemId=" + orderItemId + ", quantity=" + quantity + ", order=" + order + ", menuItem="
				+ menuItem + "]";
	}

	
	
}

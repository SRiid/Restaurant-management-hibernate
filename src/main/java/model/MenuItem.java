package model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class MenuItem {

	@Override
	public String toString() {
		return "MenuItem [itemId=" + itemId + ", name=" + name + ", price=" + price + ", category=" + category
				+ "]";
	}
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int itemId;

	private String name;
	private double price;
	private String category;

    public List<OrderItem> getOrderItems() {
		return orderItems;
	}
	public void setOrderItems(List<OrderItem> orderItems) {
		this.orderItems = orderItems;
	}
	@OneToMany(mappedBy = "menuItem")
    private List<OrderItem> orderItems;

	public int getItemId() {
		return itemId;
	}
	public void setItemId(int itemId) {
		this.itemId = itemId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public MenuItem( String name, double price, String category) {
		super();
		
		this.name = name;
		this.price = price;
		this.category = category;
	}
	public MenuItem() {
		super();
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
}

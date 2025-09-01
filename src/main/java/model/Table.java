package model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
@jakarta.persistence.Table(name="tableBooking")
public class Table {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int tableId;
	private int capacity;
	private String location;
	

    @OneToMany(mappedBy = "table")
    private List<Reservation> reservations;
    
	public Table() {
		super();
	}
	public Table( int capacity, String location) {
		super();
		//this.tableId = tableId;
		this.capacity = capacity;
		this.location = location;
	}
	public List<Reservation> getReservations() {
		return reservations;
	}
	public void setReservations(List<Reservation> reservations) {
		this.reservations = reservations;
	}
	public int getTableId() {
		return tableId;
	}
	public void setTableId(int tableId) {
		this.tableId = tableId;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	@Override
	public String toString() {
		return "Table [tableId=" + tableId + ", capacity=" + capacity + ", location=" + location + "]";
	}
	
	
	
}

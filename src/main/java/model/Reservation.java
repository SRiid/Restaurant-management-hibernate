package model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Reservation {

	@Override
	public String toString() {
		return "Reservation [reservationId=" + reservationId + ", date=" + date + ", time=" + time + "]";
	}
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int reservationId;
	private LocalDate date;
	private LocalTime time;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "table_id")
    private Table table;
    
	public Reservation() {
		super();
	}
	public Reservation( LocalDate date, LocalTime time, Customer customer, Table table) {
		super();
		//this.reservationId = reservationId;
		this.date = date;
		this.time = time;
		this.customer = customer;
		this.table = table;
	}
	public int getReservationId() {
		return reservationId;
	}
	public void setReservationId(int reservationId) {
		this.reservationId = reservationId;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public LocalTime getTime() {
		return time;
	}
	public void setTime(LocalTime time) {
		this.time = time;
	}
	
}

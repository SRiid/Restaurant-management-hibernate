package com.example.hibernate.RestaurantManagement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import model.Customer;
import model.MenuItem;
import model.Order;
import model.OrderItem;
import model.Reservation;
import model.Table;

public class App 
{
    public static void main( String[] args )
    {


  	 Customer customer1 = new Customer();
        customer1.setName("San");
        customer1.setPhone("9892680000");
        customer1.setEmail("san@gmail.com");

    	 Customer customer2 = new Customer();
         customer2.setName("Sri");
         customer2.setPhone("9899203770");
         customer2.setEmail("sri@gmail.com");

        Table tab1 = new Table(4, "outdoor");
         Table tab2 = new Table(2, "indoor");
         
         Reservation r1 = new Reservation(LocalDate.now(), LocalTime.now(), customer1, tab1);
         Reservation r2 = new Reservation(LocalDate.now(), LocalTime.now(), customer2, tab2);

    	MenuItem icecream = new MenuItem("icecream", 250, "dessert");
        MenuItem soup = new MenuItem("soup", 150.00, "starter");
        MenuItem meals=new MenuItem("meals",300,"Main Course");
        
      
        Order order1 = new Order(LocalDate.now(),customer1);
        Order order2 = new Order(LocalDate.now(),customer2);
        
        OrderItem o1 = new OrderItem(2, order1, meals); 
        OrderItem o2 = new OrderItem(1, order1, soup);  
        OrderItem o3 = new OrderItem(1, order2, soup);
    	SessionFactory sf=new Configuration()
				 .addAnnotatedClass(model.Customer.class)
				 .addAnnotatedClass(model.MenuItem.class)
				 .addAnnotatedClass(model.Order.class)
				 .addAnnotatedClass(model.OrderItem.class)
				 .addAnnotatedClass(model.Reservation.class)
				 .addAnnotatedClass(model.Table.class)
				 .configure()
				 .buildSessionFactory();
    	
		 Session session=sf.openSession();
	     Transaction t1=session.beginTransaction();


         session.save(customer1);
         session.save(customer2);

         session.save(tab1);
         session.save(tab2);

         session.save(r1);
         session.save(r2);

	     session.save(icecream);
	     session.save(meals);
	     session.save(soup);
	     session.save(order1);
	     session.save(order2);
	     session.save(o1);
	     session.save(o2);
	     session.save(o3);
	     

         System.out.println("Customers : ");
	     Query q1=session.createQuery(" from Customer");
	     List<Customer> customers=q1.getResultList() ;
	     System.out.println(customers);
   


         System.out.println("orders made are: ");
         Query q2 = session.createQuery("from Order");
         List<Order> orders = q2.getResultList();
         System.out.println(orders);
         
//         System.out.println("Reservations are: ");
//         Query q3 = session.createQuery("from Reservation");
//         List<Order> res = q2.getResultList();
//         System.out.println(res);
//         
	     t1.commit();
	     session.close();
	     
	     System.out.println("created");
    }
}

package banotique;

import java.util.*;
import javax.persistence.*;

@Entity
public class CustomerOrder {
    @Id
    @GeneratedValue
    private int id;
    private Date orderDate;
    private String status;

    @ManyToOne
    @JoinColumn(name = "customer", nullable = false)
    private Customer customer;

    @ManyToMany
    private List<Product> products;

    public CustomerOrder() {
    }

    public CustomerOrder(Customer customer, Date orderDate, String status) {
        this.customer = customer;
        this.orderDate = orderDate;
        this.status = status;
        this.products = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }
}
package com.forma.shop.order;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;import java.util.*;
@Entity @Table(name="orders") public class Order {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String customerEmail;
 @Column(nullable=false) private String status="PLACED";
 @Column(nullable=false,precision=12,scale=2) private BigDecimal total;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.EAGER) private List<OrderItem> items=new ArrayList<>();
 protected Order(){} public Order(String email,BigDecimal total){this.customerEmail=email;this.total=total;}
 public Long getId(){return id;} public String getCustomerEmail(){return customerEmail;} public String getStatus(){return status;} public BigDecimal getTotal(){return total;} public Instant getCreatedAt(){return createdAt;} public List<OrderItem> getItems(){return items;} public void addItem(OrderItem item){items.add(item);item.setOrder(this);}
}

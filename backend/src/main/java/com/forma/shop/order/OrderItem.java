package com.forma.shop.order;
import jakarta.persistence.*;import java.math.BigDecimal;
@Entity @Table(name="order_items") public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="order_id") private Order order;
 @Column(nullable=false) private Long productId;@Column(nullable=false) private String productName;@Column(nullable=false,precision=12,scale=2) private BigDecimal unitPrice;@Column(nullable=false) private Integer quantity;
 protected OrderItem(){} public OrderItem(Long id,String name,BigDecimal price,Integer quantity){this.productId=id;this.productName=name;this.unitPrice=price;this.quantity=quantity;}
 void setOrder(Order o){order=o;}public Long getId(){return id;}public Long getProductId(){return productId;}public String getProductName(){return productName;}public BigDecimal getUnitPrice(){return unitPrice;}public Integer getQuantity(){return quantity;}
}

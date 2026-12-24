package com.forma.shop.order;
import jakarta.validation.Valid;import org.springframework.http.HttpStatus;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;import java.util.List;
@RestController @RequestMapping("/api/orders") public class OrderController {
 private final OrderService service;private final OrderRepository orders;public OrderController(OrderService s,OrderRepository o){service=s;orders=o;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Order create(@Valid @RequestBody OrderService.CreateOrderRequest r,Authentication a){return service.create(a.getName(),r);}
 @GetMapping public List<Order> mine(Authentication a){return orders.findByCustomerEmailOrderByCreatedAtDesc(a.getName());}
 @GetMapping("/{id}") public Order one(@PathVariable Long id,Authentication a){return orders.findById(id).filter(o->o.getCustomerEmail().equals(a.getName())).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));}
}

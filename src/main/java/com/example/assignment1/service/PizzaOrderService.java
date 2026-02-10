package com.example.assignment1.service;

import com.example.assignment1.model.PizzaOrder;
import com.example.assignment1.model.Size;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PizzaOrderService {

    private final List<PizzaOrder> orders = new ArrayList<>();
    private Long idCounter = 1L;

    public PizzaOrder placeOrder(PizzaOrder order) {

        double basePrice = switch (order.getSize()) {
            case SMALL -> 8.00;
            case MEDIUM -> 10.00;
            case LARGE -> 12.00;
        };

        double toppingsCost =
                (order.getToppings() == null ? 0 :
                        order.getToppings().size() * 1.25);

        double subtotal =
                (basePrice + toppingsCost) * order.getQuantity();

        double discount = 0;
        if (order.getQuantity() > 3) {
            discount = subtotal * 0.10;
        }

        double deliveryFee = order.isDelivery() ? 3.99 : 0;

        double taxedAmount =
                (subtotal - discount) + deliveryFee;

        double tax = taxedAmount * 0.13;

        double total = taxedAmount + tax;

        order.setSubtotal(subtotal);
        order.setDiscountAmount(discount);
        order.setTax(tax);
        order.setTotal(total);
        order.setOrderTime(LocalDateTime.now());
        order.setId(idCounter++);

        orders.add(order);

        return order;
    }

    public List<PizzaOrder> getAllOrders() {
        return orders;
    }
}
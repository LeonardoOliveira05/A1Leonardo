// Leonardo Oliveira 991733231

package com.example.assignment1.model;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

public class PizzaOrder {

    private Long id;

    @NotBlank(message = "Customer name is required")
    private String customerName;

    private Size size;
    private Crust crust;

    private List<Topping> toppings;

    @Min(value = 1, message = "Min quantity is 1")
    @Max(value = 10, message = "Max quantity is 10")
    private int quantity;

    private boolean delivery;

    private String deliveryAddress;

    private double subtotal;
    private double discountAmount;
    private double tax;
    private double total;

    private LocalDateTime orderTime;

    // Getters & Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public Size getSize() { return size; }
    public void setSize(Size size) { this.size = size; }

    public Crust getCrust() { return crust; }
    public void setCrust(Crust crust) { this.crust = crust; }

    public List<Topping> getToppings() { return toppings; }
    public void setToppings(List<Topping> toppings) { this.toppings = toppings; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public boolean isDelivery() { return delivery; }
    public void setDelivery(boolean delivery) { this.delivery = delivery; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public double getDiscountAmount() { return discountAmount; }
    public void setDiscountAmount(double discountAmount) { this.discountAmount = discountAmount; }

    public double getTax() { return tax; }
    public void setTax(double tax) { this.tax = tax; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public LocalDateTime getOrderTime() { return orderTime; }
    public void setOrderTime(LocalDateTime orderTime) { this.orderTime = orderTime; }
}

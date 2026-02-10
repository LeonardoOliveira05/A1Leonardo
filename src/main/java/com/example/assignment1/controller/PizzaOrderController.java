// Leonardo Oliveira 991733231

package com.example.assignment1.controller;

import com.example.assignment1.model.*;
import com.example.assignment1.service.PizzaOrderService;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class PizzaOrderController {

    private final PizzaOrderService service;

    public PizzaOrderController(PizzaOrderService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("order", new PizzaOrder());
        model.addAttribute("sizes", Size.values());
        model.addAttribute("crusts", Crust.values());
        model.addAttribute("toppings", Topping.values());
        return "order-form";
    }

    @PostMapping("/submit")
    public String submitOrder(
            @Valid @ModelAttribute("order") PizzaOrder order,
            BindingResult result,
            Model model) {

        if (order.isDelivery() &&
                (order.getDeliveryAddress() == null ||
                        order.getDeliveryAddress().isBlank())) {
            result.rejectValue(
                    "deliveryAddress",
                    "error.order",
                    "Address required for delivery");
        }

        if (result.hasErrors()) {
            model.addAttribute("sizes", Size.values());
            model.addAttribute("crusts", Crust.values());
            model.addAttribute("toppings", Topping.values());
            return "order-form";
        }

        PizzaOrder saved = service.placeOrder(order);
        model.addAttribute("order", saved);
        return "order-summary";
    }

    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("orders", service.getAllOrders());
        return "order-history";
    }
}
package com.bookstore.controller;

import com.bookstore.config.CustomUserDetails;
import com.bookstore.entity.Order;
import com.bookstore.entity.User;
import com.bookstore.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String getUserOrders(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User user = userDetails.getUser();
        List<Order> orders = orderService.getUserOrders(user);
        model.addAttribute("orders", orders);
        return "orders";
    }

    @GetMapping("/{trackingNumber}")
    public String getOrderDetails(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable("trackingNumber") String trackingNumber,
            Model model) {

        User user = userDetails.getUser();
        Optional<Order> orderOpt = orderService.getOrderByTrackingNumber(trackingNumber);

        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            // Restrict user to view only their own order unless they are an admin
            if (order.getUser().getId().equals(user.getId()) || user.getRole().name().equals("ROLE_ADMIN")) {
                model.addAttribute("order", order);
                return "order-detail";
            }
        }

        return "redirect:/orders";
    }
}

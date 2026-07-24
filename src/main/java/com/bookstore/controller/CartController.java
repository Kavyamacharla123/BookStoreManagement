package com.bookstore.controller;

import com.bookstore.config.CustomUserDetails;
import com.bookstore.entity.CartItem;
import com.bookstore.entity.User;
import com.bookstore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public String viewCart(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User user = userDetails.getUser();
        List<CartItem> cartItems = cartService.getCartItems(user);
        BigDecimal total = cartService.calculateTotal(user);

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
        return "cart";
    }

    @PostMapping("/add")
    public String addToCart(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam("bookId") Long bookId,
            @RequestParam(name = "quantity", defaultValue = "1") Integer quantity,
            RedirectAttributes redirectAttributes) {

        User user = userDetails.getUser();
        try {
            cartService.addToCart(user, bookId, quantity);
            redirectAttributes.addFlashAttribute("successMessage", "Book added to cart!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String updateQuantity(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam("cartItemId") Long cartItemId,
            @RequestParam("quantity") Integer quantity,
            RedirectAttributes redirectAttributes) {

        User user = userDetails.getUser();
        cartService.updateQuantity(user, cartItemId, quantity);
        redirectAttributes.addFlashAttribute("successMessage", "Cart updated successfully.");
        return "redirect:/cart";
    }

    @PostMapping("/remove/{id}")
    public String removeItem(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable("id") Long cartItemId,
            RedirectAttributes redirectAttributes) {

        User user = userDetails.getUser();
        cartService.removeFromCart(user, cartItemId);
        redirectAttributes.addFlashAttribute("successMessage", "Item removed from cart.");
        return "redirect:/cart";
    }
}

package com.example.demowithmany.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demowithmany.service.CartService;

@Controller
@RequestMapping("/cart")
public class CartController {
    
    @Autowired
    private CartService cartService;

    // ADD ITEM TO CART
    @PostMapping("/add/{productId}")
    public String addToCart(@PathVariable Long productId, Principal principal) {

        if (principal == null) {
            return "redirect:/login";  // user not logged in
        }

        cartService.addToCart(principal.getName(), productId);
        return "redirect:/cart/view";
    }

    // VIEW CART
    @GetMapping("/view")
    public String viewCart(Model model, Principal principal) {

        if (principal == null) {
            return "redirect:/login";  
        }

        model.addAttribute("items", cartService.getCartItems(principal.getName()));
        return "cart";   // loads cart.html
    }
}

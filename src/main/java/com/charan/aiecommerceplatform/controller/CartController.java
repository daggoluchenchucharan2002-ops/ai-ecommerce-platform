package com.charan.aiecommerceplatform.controller;

import com.charan.aiecommerceplatform.dto.CartDTO;
import com.charan.aiecommerceplatform.entity.Cart;
import com.charan.aiecommerceplatform.service.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public Cart addToCart(@Valid @RequestBody CartDTO cartDTO) {
        return cartService.addToCart(cartDTO.getProductId(), cartDTO.getQuantity());
    }

    @GetMapping
    public List<Cart> getCartItems() {
        return cartService.getCartItems();
    }

    @DeleteMapping("/{cartId}")
    public String removeFromCart(@PathVariable Long cartId) {
        cartService.removeFromCart(cartId);
        return "Item removed from cart successfully";
    }
}
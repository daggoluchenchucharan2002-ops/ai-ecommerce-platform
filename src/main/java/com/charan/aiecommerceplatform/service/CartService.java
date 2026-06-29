package com.charan.aiecommerceplatform.service;

import com.charan.aiecommerceplatform.entity.Cart;
import com.charan.aiecommerceplatform.entity.Product;
import com.charan.aiecommerceplatform.repository.CartRepository;
import com.charan.aiecommerceplatform.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    public Cart addToCart(Long productId, Integer quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Cart cart = new Cart();
        cart.setProductId(product.getId());
        cart.setProductName(product.getName());
        cart.setPrice(product.getPrice());
        cart.setQuantity(quantity);
        cart.setTotalPrice(product.getPrice() * quantity);

        return cartRepository.save(cart);
    }

    public List<Cart> getCartItems() {
        return cartRepository.findAll();
    }

    public void removeFromCart(Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        cartRepository.delete(cart);
    }
}
package com.api.controller;

import com.api.dto.CartDTO;
import com.api.dto.CartItemDTO;
import com.api.model.Product;
import com.api.model.User;
import com.api.service.CartService;
import com.api.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cart")
public class CartController {
    private final CartService cartService;
    private final ProductService productService;


    @PostMapping("addItem")
    public CartItemDTO addItem(@RequestParam int quantity,
                               @RequestParam Long productId ,
                               Authentication authentication
    ) {
        User user = (User) authentication.getPrincipal();
        Product product = productService.getProductEntityById(productId);
      return cartService.addItem(quantity, user, product);
    }
    @GetMapping("getItems")
    public CartDTO getCart(Authentication authentication) {
         User user = (User) authentication.getPrincipal();

        return cartService.getCartItems( user);
    }

    @DeleteMapping("cartItems/{productId}")
    public String deleteItem(@PathVariable Long productId , Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return  cartService.deleteItem(productId, user);
    }
}

package com.api.service;

import com.api.dto.CartItemDTO;
import com.api.dto.ProductMinDTO;
import com.api.model.Cart;
import com.api.model.CartItem;
import com.api.model.Product;
import com.api.model.User;
import com.api.repository.CartRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CartService {
    private final CartRepository cartRepository;

    private CartItemDTO mapToCartItemDTO(CartItem item) {
     Product product = item.getProduct();
        ProductMinDTO productDTO = ProductMinDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .build();

        return CartItemDTO.builder()
                .id(item.getId())
                .product(productDTO)
                .quantity(item.getQuantity())
                .subtotal(
                        product.getPrice().multiply(
                                BigDecimal.valueOf(item.getQuantity())
                        )
                )
                .build();
    }

    public CartItemDTO addItem(int quantity, User user , Product product) {
        if(quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than 0");
        }

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart Not Found"));

        Optional<CartItem> existItems = cart.getItems().stream()
                .filter(item -> item.getProduct()
                        .getId().equals(product.getId())).findFirst();

        int currentQuantity = existItems
                .map(CartItem::getQuantity)
                .orElse(0);


        if (currentQuantity + quantity > product.getQuantity()) {
            throw new RuntimeException("Not enough stock available");
        }

        CartItem item;

        if (existItems.isPresent()) {

            item = existItems.get();
            item.setQuantity(item.getQuantity() + quantity);

        } else {

            item = CartItem.builder()
                    .product(product)
                    .quantity(quantity)
                    .cart(cart)
                    .build();

            cart.getItems().add(item);
        }


        cartRepository.save(cart);

        return mapToCartItemDTO(item) ;

    }
    public Cart getCartItems(User user) {
        return cartRepository.findByUser(user).orElseThrow(()-> new RuntimeException("User Not Found "));
    }
}

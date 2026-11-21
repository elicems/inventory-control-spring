package com.crud.training.controller;

import com.crud.training.dto.CartItemsRequest;
import com.crud.training.model.Cart;
import com.crud.training.services.CartService;
import com.crud.training.services.ProductServices;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/cart")
public class CartController {
    private final CartService service;

    private final ProductServices services;

    public CartController(CartService service, ProductServices services){
        this.service = service;
        this.services = services;
    }

    @GetMapping(value = "/userCart/{UserId}")
    public ResponseEntity<Cart> findCartByUserId(@PathVariable Long userId){
        Cart cart = service.findCartByUserId(userId);
        return ResponseEntity.ok().body(cart);
    }
    @PostMapping(value = "/userCart/{userId}")
    public ResponseEntity<Cart> addItemInUserCart(@PathVariable Long userId, @RequestBody @Valid CartItemsRequest request){
        Cart cart = service.addItemInUserCart(userId,request);
        return ResponseEntity.ok().body(cart);
    }

}

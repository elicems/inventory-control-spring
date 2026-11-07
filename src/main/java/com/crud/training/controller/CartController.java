package com.crud.training.controller;

import com.crud.training.dto.CartItemsRequest;
import com.crud.training.model.Cart;
import com.crud.training.model.CartItem;
import com.crud.training.model.Product;
import com.crud.training.services.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/api/cart")
public class CartController {
    private final CartService service;

    public CartController(CartService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Cart>> findAll(){
        List<Cart> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/cartItem/{id}")
    public ResponseEntity<Cart> findById(@PathVariable Long id){
        Cart cart = service.findById(id);
        return ResponseEntity.ok().body(cart);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping(value = "/{id}")
    public ResponseEntity<Cart> insert(@PathVariable Long id, CartItemsRequest request, Cart cart){
        cart = service.insert(request);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(cart.getId()).toUri();
        return ResponseEntity.created(uri).body(cart);
    }




}

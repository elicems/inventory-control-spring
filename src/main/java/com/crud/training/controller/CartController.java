package com.crud.training.controller;

import com.crud.training.dto.CartItemsRequest;
import com.crud.training.dto.CartResponse;
import com.crud.training.model.Cart;
import com.crud.training.services.CartService;
import com.crud.training.services.ProductServices;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/api/carts")
public class CartController {
    private final CartService service;

    private final ProductServices services;

    public CartController(CartService service, ProductServices services){
        this.service = service;
        this.services = services;
    }

    @GetMapping
    public ResponseEntity<List<Cart>> findAll(){
        List<Cart> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{Id}")
    public ResponseEntity<Cart> findCartByUserId(@PathVariable Long Id){
        Cart cart = service.findById(Id);
        return ResponseEntity.ok().body(cart);
    }

    @PostMapping(value = "/{id}")
    public ResponseEntity<Cart> addItem(@RequestBody CartItemsRequest item, @PathVariable Long id){
        Cart cart = service.findById(id);
        cart = service.addItems(item,cart);
        return ResponseEntity.ok().body(cart);
    }

}

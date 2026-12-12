package com.crud.training.controller;

import com.crud.training.dto.ApiResponse;
import com.crud.training.dto.CartResponse;
import com.crud.training.model.Cart;
import com.crud.training.services.CartService;
import com.crud.training.services.ProductServices;
import com.crud.training.services.exceptions.ObjectNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping(value = "/api/cart")
public class CartController {
    private final CartService service;

    private final ProductServices services;

    public CartController(CartService service, ProductServices services){
        this.service = service;
        this.services = services;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getCart(@PathVariable Long id){
        try{
            Cart cart = service.getCart(id);
            return ResponseEntity.ok(new ApiResponse("Sucess",cart));
        }catch (ObjectNotFoundException e){
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
        }
    }

    @GetMapping("/{id}/total-price")
    public ResponseEntity<ApiResponse> getTotalAmount(@PathVariable Long id){
        try {
            Double totalAmount = service.getTotalAmount(id);
            return ResponseEntity.ok(new ApiResponse("Total price",totalAmount));
        }catch (ObjectNotFoundException e){
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
        }
    }

}

package com.crud.training.controller;

import com.crud.training.dto.ApiResponse;
import com.crud.training.services.CartItemService;
import com.crud.training.services.CartService;
import com.crud.training.services.exceptions.ObjectNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping(value = "api/cartItem")
public class CartItemController {
    private final CartItemService cartItemService;
    private final CartService cartService;

    public CartItemController(CartItemService cartItemService, CartService cartService) {
        this.cartItemService = cartItemService;
        this.cartService = cartService;
    }

    @PostMapping("/item/add")
    public ResponseEntity<ApiResponse> addCartItem(@RequestParam(required = false) Long cartId,
                                                   @RequestParam Long productId,
                                                   @RequestParam Integer quantity){
        try {
            if(cartId == null){
                cartId = cartService.initializeNewCart();
            }
            cartItemService.addItemToCart(cartId,productId,quantity);
            return ResponseEntity.ok(new ApiResponse("Add item sucess",null));
        }catch (ObjectNotFoundException e){
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
        }
    }

    @PatchMapping("item/edit")
    public ResponseEntity<ApiResponse> editCartItem(@RequestParam(required = false) Long cartId,
                                                    @RequestParam Long productId,
                                                    @RequestParam Integer quantity){
        try {
            cartItemService.editItemQuantity(cartId,productId,quantity);
            return ResponseEntity.ok(new ApiResponse("Quantity changed",null));
        }catch (ObjectNotFoundException e){
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
        }
    }

    @DeleteMapping("item/delete")
    public ResponseEntity<ApiResponse> removeItemOfCart(@RequestParam(required = false) Long cartId,
                                                        @RequestParam Long productId){
        try{
            cartItemService.removeItemFromCart(cartId,productId);
            return ResponseEntity.ok(new ApiResponse("Item removed",null));
        }catch (ObjectNotFoundException e){
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
        }
    }
}

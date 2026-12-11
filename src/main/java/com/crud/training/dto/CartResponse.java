package com.crud.training.dto;

import com.crud.training.model.Cart;
import com.crud.training.model.CartItem;
import com.crud.training.model.Product;
import com.crud.training.model.User;
import java.util.Set;
import java.util.stream.Collectors;

public record CartResponse(Long id, User user, Set<CartItem> items) {

    public record CartItem(Product product,Integer quantity){}

    public static CartResponse from(Cart c){
        Set<CartItem> items = c.getItems().stream().map(i -> new CartItem(i.getProduct(),i.getQuantity())).collect(Collectors.toSet());
        return new CartResponse(c.getId(),c.getUser(),items);
    }
}

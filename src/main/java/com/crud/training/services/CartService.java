package com.crud.training.services;

import com.crud.training.dto.CartItemsRequest;
import com.crud.training.dto.CartResponse;
import com.crud.training.model.Cart;
import com.crud.training.model.CartItem;
import com.crud.training.model.Product;
import com.crud.training.repositories.CartRepository;
import com.crud.training.repositories.UserRepository;
import com.crud.training.services.exceptions.ObjectNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class CartService {
    private final CartRepository cartRepository;
    private final AtomicLong idCartGenerator = new AtomicLong(0);

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public Cart getCart(Long id){
        Cart cart = cartRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Cart not found"));
        Double totalAmount = cart.getTotalAmount();
        cart.setTotalAmount(totalAmount);
        return cartRepository.save(cart);
    }

    public Long initializeNewCart(){
        Cart cart = new Cart();
        Long newCartId = idCartGenerator.incrementAndGet();
        cart.setId(newCartId);
        return cartRepository.save(cart).getId();
    }
    public Cart getCartByUserId(Long id){
        return cartRepository.findByUserId(id);
    }

    public Double getTotalAmount(Long id){
        Cart cart = getCart(id);
        return cart.getTotalAmount();
    }

}




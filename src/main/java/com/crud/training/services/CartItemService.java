package com.crud.training.services;

import com.crud.training.dto.CartResponse;
import com.crud.training.model.Cart;
import com.crud.training.model.CartItem;
import com.crud.training.model.Product;
import com.crud.training.repositories.CartItemRepository;
import com.crud.training.repositories.CartRepository;
import com.crud.training.services.exceptions.DatabaseException;
import com.crud.training.services.exceptions.ObjectNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

@Service
public class CartItemService {
    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;
    private final CartService cartService;
    private final ProductServices productServices;

    public CartItemService(CartItemRepository cartItemRepository, CartRepository cartRepository, CartService cartService, ProductServices productServices) {
        this.cartItemRepository = cartItemRepository;
        this.cartRepository = cartRepository;
        this.cartService = cartService;
        this.productServices = productServices;
    }

    public void addItemToCart(Long cartId,Long productId,Integer quantity){
        Cart cart = cartService.getCart(cartId);
        Product product = productServices.findById(productId);
        CartItem cartItem = cart.getItems().
                stream().
                filter(i -> i.getProduct().getId().equals(productId)).
                findFirst().
                orElse(new CartItem());
        if(cartItem.getId() == null){
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cartItem.setUnitPrice(product.getUnitPrice());
        }else {
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        }
        cartItem.setTotalPrice();
        cart.addItem(cartItem);
        cartItemRepository.save(cartItem);
        cartRepository.save(cart);
    }

    public void editItemQuantity(Long cartId, Long productId, Integer quantity){
        Cart cart = cartService.getCart(cartId);
        cart.getItems()
                .stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .ifPresent(i -> {
                    i.setQuantity(quantity);
                    i.setUnitPrice(i.getProduct().getUnitPrice());
                    i.setTotalPrice();
                } );

        Double totalAmount = cart.getItems().stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();

        cart.setTotalAmount(totalAmount);
        cartRepository.save(cart);
    }

    public void removeItemFromCart(Long cartId, Long productId){
        Cart cart = cartService.getCart(cartId);
        CartItem itemToRemove = getCartItem(cartId,productId);
        cart.removeItem(itemToRemove);
        cartRepository.save(cart);
    }

    public CartItem getCartItem(Long cartId, Long productId){
        Cart cart = cartService.getCart(cartId);
        return cart.getItems()
                .stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new ObjectNotFoundException("Item not found"));
    }
}

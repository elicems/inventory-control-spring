package com.crud.training.services;

import com.crud.training.dto.CartItemsRequest;
import com.crud.training.model.Cart;
import com.crud.training.model.CartItem;
import com.crud.training.model.Product;
import com.crud.training.model.User;
import com.crud.training.repositories.CartRepository;
import com.crud.training.repositories.ProductRepository;
import com.crud.training.repositories.UserRepository;
import com.crud.training.services.exceptions.ObjectNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {
    private final CartRepository repo;
    private final ProductServices productServices;
    private final UserRepository userRepo;
    private final UserService userService;

    public CartService(CartRepository repo, ProductServices productServices, UserRepository userRepo, UserService userService){
        this.repo = repo;
        this.productServices = productServices;
        this.userRepo = userRepo;
        this.userService = userService;
    }

    public Cart findCartByUserId(Long userId){
        Optional<Cart> cart = repo.findCartByUser_Id(userId);
        return cart.orElseThrow(() -> new ObjectNotFoundException("Error! The user cart is null"));
    }

    public Cart addItemInUserCart(Long userId,CartItemsRequest request){
        Cart cart = findCartByUserId(userId);
        Product product = productServices.findById(request.productId());
        cart.addItem(product, request.quantity());
        return repo.save(cart);
    }
}




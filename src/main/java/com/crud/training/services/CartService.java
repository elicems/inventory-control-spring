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
import java.util.stream.Collectors;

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

    public List<Cart> findAll(){
        return repo.findAll();
    }

    public Cart findById(Long id){
        Optional<Cart> obj = repo.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException(id));
    }

    public Cart addItems(CartItemsRequest item, Cart cart){
        Product product = productServices.findById(item.productId());
        if(product.getId() == null || cart.getId() == null){
            throw new ObjectNotFoundException("Object not found");
        }
        cart.addItem(product, item.quantity());
        return repo.save(cart);
    }
}




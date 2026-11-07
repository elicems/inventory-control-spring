package com.crud.training.services;

import com.crud.training.dto.CartItemsRequest;
import com.crud.training.model.Cart;
import com.crud.training.model.CartItem;
import com.crud.training.model.Product;
import com.crud.training.model.User;
import com.crud.training.repositories.CartRepository;
import com.crud.training.repositories.ProductRepository;
import com.crud.training.repositories.UserRepository;
import com.crud.training.services.exceptions.DatabaseException;
import com.crud.training.services.exceptions.ObjectNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {
    private final CartRepository repo;
    private final UserService userService;
    private final ProductRepository productRepo;

    public CartService(CartRepository repo, UserService userService, ProductRepository productRepo){
        this.repo = repo;
        this.userService = userService;
        this.productRepo = productRepo;
    }

    public List<Cart> findAll(){
        return repo.findAll();
    }
    public Cart findById(Long id){
        Optional<Cart> obj = repo.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Product not found"));
    }
    public Cart insert(CartItemsRequest request, Long userId){
        if(request.productId() == null){
            throw new IllegalArgumentException("Error! Object is null");
        }
        User user = userService.findById(userId);
        Optional<Cart> userCart = repo.findCartByUser_Id(user.getId());
        Optional<Product> product = productRepo.findById(request.productId());
        userCart.orElseThrow(() -> new NullPointerException("Error! Cart cannot be null")).
                addItem(product.orElseThrow(() -> new NullPointerException("Product cannot be null")),
                request.quantity());

        return repo.save(userCart.orElseThrow(() -> new NullPointerException("Error! Cart is null ")));
    }
    public void delete(Long id){
        try {
            repo.deleteById(id);
        }catch (EmptyResultDataAccessException e){
            throw new ObjectNotFoundException(id);
        }catch (DataIntegrityViolationException e){
            throw new DatabaseException(e.getMessage());
        }
    }
    public Cart update(Long id,CartItem newItem){
        try{
            Cart cart1 = repo.getReferenceById(id);
            updateData(cart1,newItem);
            return repo.save(cart1);
        }catch (ObjectNotFoundException e){
            throw new ObjectNotFoundException(id);
        }
    }
    private void updateData(Cart cart,CartItem newItem){
        List<CartItem> list = cart.getItems();
        for(CartItem item: list){
            item.setQuantity(newItem.getQuantity());
        }
    }


}

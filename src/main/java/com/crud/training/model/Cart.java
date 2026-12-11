package com.crud.training.model;

import com.crud.training.services.exceptions.DatabaseException;
import com.crud.training.services.exceptions.ObjectNotFoundException;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "shopping_cart")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;


    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;


    @JsonIgnore
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CartItem> items = new HashSet<>();

    private Double totalAmount;


    public Double getTotal(){
        double sum = 0.0;
        for(CartItem item:items){
            sum += item.getSubTotal();
        }
        return sum;
    }

    public void addItem(Product product, Integer quantity){
        if(product != null && quantity > 0){
            if (!found(product)){
                items.add(new CartItem(this,product,quantity));
            }else {
                sumQuantityIfAProductExists(product,quantity);
            }
        }else {
            throw new ObjectNotFoundException("Product not found");
        }
    }

    private void sumQuantityIfAProductExists(Product newProduct, Integer quantity){
        if (found(newProduct)){
            newProduct.setQuantity(newProduct.getQuantity() + quantity);
        }
    }
    private boolean found(Product product){
        return items.stream().anyMatch(i -> i.getProduct().getId().equals(product.getId()));
    }
}

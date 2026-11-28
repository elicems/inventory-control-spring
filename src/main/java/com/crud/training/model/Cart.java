package com.crud.training.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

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

    @OneToOne(mappedBy = "cart",orphanRemoval = true)
    @JsonIgnore
    private User user;

    @JsonIgnore
    @OneToMany(mappedBy = "pk.cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    public Double getTotal(){
        Double sum = 0.0;
        for(CartItem item : items){
            sum += item.getSubTotal();
        }
        return sum;
    }

    public void addItem(Product product, Integer quantity){
        if(found(product)){
            sumQuantity(product,quantity);
            return;
        }
        items.add(new CartItem(this,product,quantity));
    }

    private void sumQuantity(Product newProduct, Integer quantity){
        for(CartItem i : items){
            if(i.getProduct().getId().equals(newProduct.getId())){
                i.setQuantity(quantity + i.getQuantity());
            }
        }
    }
    private boolean found(Product product){
        return items.stream().anyMatch(i -> i.getProduct().getId().equals(product.getId()));
    }
}

package com.crud.training.model;

import com.crud.training.services.exceptions.DatabaseException;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table(name = "users")
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String email;

    @JsonManagedReference
    @OneToOne(cascade = CascadeType.ALL,orphanRemoval = true)
    @JoinColumn(name = "cart_id",referencedColumnName = "id")
    private Cart cart;

    public static boolean isAValidEmail(User user){
        if(!user.getEmail().trim().contains("@")){
            return false;
        }
        return true;
    }

    public void initializeCart(Cart cart){
        if(cart == null){
            throw new IllegalArgumentException("Error! the cart cannot be null");
        }
        this.cart = cart;
        cart.setUser(this);
    }

}

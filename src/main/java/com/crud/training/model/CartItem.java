package com.crud.training.model;

import com.crud.training.model.pk.CartItemPK;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
public class CartItem {
    @EmbeddedId
    private CartItemPK pk = new CartItemPK();
    private Integer quantity;

    public CartItem(Cart cart,Product product,Integer quantity){
        pk.setCart(cart);
        pk.setProduct(product);
        this.quantity = quantity;
    }

    @JsonIgnore
    public Cart getCart(){
        return pk.getCart();
    }
    public void setCart(Cart cart){
        pk.setCart(cart);
    }

    public Product getProduct(){
        return pk.getProduct();
    }
    public void setProduct(Product product){
        pk.setProduct(product);
    }
    public Double getSubTotal(){
        if (getProduct().getUnitPrice() == null || quantity == null){
            return null;
        }
        return getProduct().getUnitPrice() * quantity;
    }
}

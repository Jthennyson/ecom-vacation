package io.reflectoring.demo.services;

import io.reflectoring.demo.entities.Cart;
import io.reflectoring.demo.entities.CartItem;
import io.reflectoring.demo.entities.Customer;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class Purchase {

    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;


}

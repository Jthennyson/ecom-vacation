package io.reflectoring.demo.services;
import io.reflectoring.demo.entities.*;
import io.reflectoring.demo.dao.*;


import io.reflectoring.demo.dao.CartItemRepository;
import io.reflectoring.demo.dao.CartRepository;
import io.reflectoring.demo.dao.CustomerRepository;
import io.reflectoring.demo.entities.Cart;
import io.reflectoring.demo.entities.CartItem;
import io.reflectoring.demo.entities.Customer;
import io.reflectoring.demo.entities.StatusType;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private final CustomerRepository customerRepository;
    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;

    public CheckoutServiceImpl(CustomerRepository customerRepository, CartItemRepository cartItemRepository, CartRepository cartRepository) {
        this.customerRepository = customerRepository;
        this.cartItemRepository = cartItemRepository;
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        // Get order info
        Customer customer = purchase.getCustomer();

        if (customer.getId() != null) {
            customer = customerRepository.findById(customer.getId())
                    .orElseThrow(() -> new RuntimeException("Customer not found"));
        }

        Cart cart = purchase.getCart();
        Set<CartItem> cartItems = purchase.getCartItems();

        //new cart
        cart.setId(null);

        // Generate tracking number
        String trackingNumber = UUID.randomUUID().toString();
        cart.setOrderTrackingNumber(trackingNumber);
        cart.setStatus(StatusType.ordered);

        // Link cart to customer and save customer
        cart.setCustomer(customer);
        //saves to database
        customerRepository.save(customer);

        //save cart
        Cart savedCart = cartRepository.save(cart);

        //save cart item
        for (CartItem item : cartItems) {
            item.setId(null);
            item.setCart(savedCart);
            cartItemRepository.save(item);
        }




        return new PurchaseResponse(trackingNumber);
    }
}

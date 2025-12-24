package io.reflectoring.demo.controllers;

import io.reflectoring.demo.services.CheckoutService;
import io.reflectoring.demo.services.Purchase;
import io.reflectoring.demo.services.PurchaseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {
    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }
    @PostMapping("/purchase")
    public ResponseEntity<?> placeOrder(@RequestBody Purchase purchase) {

        // EMPTY CART VALIDATION
        if (purchase.getCart() == null ||
                purchase.getCartItems() == null ||
                purchase.getCartItems().isEmpty()) {

            return ResponseEntity
                    .badRequest()
                    .body("Cart can't be empty");
        }
        else {
            PurchaseResponse response = checkoutService.placeOrder(purchase);
            return ResponseEntity.ok(response);
        }
    }
}



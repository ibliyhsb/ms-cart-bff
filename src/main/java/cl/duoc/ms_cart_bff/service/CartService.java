package cl.duoc.ms_cart_bff.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import cl.duoc.ms_cart_bff.clients.CartBsFeingClient;
import cl.duoc.ms_cart_bff.model.dto.AddCartItemRequest;

@Service
public class CartService {
    
    @Autowired
    CartBsFeingClient cartBsFeingClient;

    public ResponseEntity<?> getCartById(Long idCart) {
        return ResponseEntity.ok(cartBsFeingClient.getCartById(idCart));
    }

    public ResponseEntity<?> getByCustomerId(Long customerId) {
        return ResponseEntity.ok(cartBsFeingClient.getByCustomerId(customerId));
    }

    public ResponseEntity<String> insertCart(Long idCustomer) {
        return cartBsFeingClient.insertCart(idCustomer);
    }

    public ResponseEntity<?> addItem(Long idCart, AddCartItemRequest request) {
        return cartBsFeingClient.addItem(idCart, request);
    }

    public ResponseEntity<?> updateQuantity(Long idCart, String itemId, Integer quantity) {
        return cartBsFeingClient.updateQuantity(idCart, itemId, quantity);
    }

    public ResponseEntity<String> removeItem(Long idCart, String itemId) {
        return cartBsFeingClient.removeItem(idCart, itemId);
    }

    public ResponseEntity<String> clearCart(Long idCart) {
        return cartBsFeingClient.clearCart(idCart);
    }

    public ResponseEntity<?> applyCoupon(Long idCart, String couponCode) {
        return cartBsFeingClient.applyCoupon(idCart, couponCode);
    }

    // Métodos legacy
    public ResponseEntity<String> insertProduct(Long idProduct, Long idCart) {
        return cartBsFeingClient.insertProduct(idProduct, idCart);
    }

    public ResponseEntity<String> deleteProduct(String productName, Long idCart) {
        return cartBsFeingClient.deleteProduct(productName, idCart);
    }
}
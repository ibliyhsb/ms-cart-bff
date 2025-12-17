package cl.duoc.ms_cart_bff.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.duoc.ms_cart_bff.model.dto.AddCartItemRequest;

@FeignClient(name = "ms-cart-bs", url = "http://localhost:8181")
public interface CartBsFeingClient {

    @GetMapping("/api/Cart/getCartById/{idCart}")
    ResponseEntity<?> getCartById(@PathVariable("idCart") Long idCart);

    @GetMapping("/api/Cart/getByCustomerId/{customerId}")
    ResponseEntity<?> getByCustomerId(@PathVariable("customerId") Long customerId);

    @PostMapping("/api/Cart/insertCart/{idCustomer}")
    ResponseEntity<String> insertCart(@PathVariable("idCustomer") Long idCustomer);

    @PostMapping("/api/Cart/addItem/{idCart}")
    ResponseEntity<?> addItem(@PathVariable("idCart") Long idCart, @RequestBody AddCartItemRequest request);

    @PutMapping("/api/Cart/updateQuantity/{idCart}/{itemId}/{quantity}")
    ResponseEntity<?> updateQuantity(
            @PathVariable("idCart") Long idCart,
            @PathVariable("itemId") String itemId,
            @PathVariable("quantity") Integer quantity);

    @DeleteMapping("/api/Cart/removeItem/{idCart}/{itemId}")
    ResponseEntity<String> removeItem(
            @PathVariable("idCart") Long idCart,
            @PathVariable("itemId") String itemId);

    @DeleteMapping("/api/Cart/clear/{idCart}")
    ResponseEntity<String> clearCart(@PathVariable("idCart") Long idCart);

    @PostMapping("/api/Cart/applyCoupon/{idCart}/{couponCode}")
    ResponseEntity<?> applyCoupon(
            @PathVariable("idCart") Long idCart,
            @PathVariable("couponCode") String couponCode);

    // Legacy endpoints
    @PostMapping("/api/Cart/insertProduct/{idProduct}/{idCart}")
    ResponseEntity<String> insertProduct(
            @PathVariable("idProduct") Long idProduct,
            @PathVariable("idCart") Long idCart);

    @DeleteMapping("/api/Cart/deleteProduct/{productName}/{idCart}")
    ResponseEntity<String> deleteProduct(
            @PathVariable("productName") String productName,
            @PathVariable("idCart") Long idCart);
}
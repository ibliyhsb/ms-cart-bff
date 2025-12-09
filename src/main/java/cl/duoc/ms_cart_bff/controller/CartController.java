package cl.duoc.ms_cart_bff.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.duoc.ms_cart_bff.model.dto.AddCartItemRequest;
import cl.duoc.ms_cart_bff.service.CartService;
import feign.FeignException.FeignClientException;

@RestController
@RequestMapping("/api/Cart")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174"}, allowCredentials = "true")
public class CartController {

    @Autowired
    CartService cartService;

    // Obtener carrito por ID
    @GetMapping("/getCartById/{idCart}")
    public ResponseEntity<?> getCartById(@PathVariable("idCart") Long idCart) {
        return cartService.getCartById(idCart);
    }

    // Obtener carrito por ID de customer (NUEVO)
    @GetMapping("/getByCustomerId/{customerId}")
    public ResponseEntity<?> getByCustomerId(@PathVariable("customerId") Long customerId) {
        try {
            return cartService.getByCustomerId(customerId);
        } catch (FeignClientException feignClientException) {
            return ResponseEntity.status(feignClientException.status()).body(feignClientException.contentUTF8());
        }
    }

    // Crear carrito para un customer
    @PostMapping("/insertCart/{idCustomer}")
    public ResponseEntity<String> insertCart(@PathVariable("idCustomer") Long idCustomer) {
        try {
            return cartService.insertCart(idCustomer);
        } catch (FeignClientException feignClientException) {
            return ResponseEntity.status(feignClientException.status()).body(feignClientException.contentUTF8());
        }
    }

    // Agregar item al carrito con detalles (NUEVO - reemplaza insertProduct)
    @PostMapping("/addItem/{idCart}")
    public ResponseEntity<?> addItem(
            @PathVariable("idCart") Long idCart,
            @RequestBody AddCartItemRequest request) {
        try {
            return cartService.addItem(idCart, request);
        } catch (FeignClientException feignClientException) {
            return ResponseEntity.status(feignClientException.status()).body(feignClientException.contentUTF8());
        }
    }

    // Actualizar cantidad de un item (NUEVO)
    @PutMapping("/updateQuantity/{idCart}/{itemId}/{quantity}")
    public ResponseEntity<?> updateQuantity(
            @PathVariable("idCart") Long idCart,
            @PathVariable("itemId") String itemId,
            @PathVariable("quantity") Integer quantity) {
        try {
            return cartService.updateQuantity(idCart, itemId, quantity);
        } catch (FeignClientException feignClientException) {
            return ResponseEntity.status(feignClientException.status()).body(feignClientException.contentUTF8());
        }
    }

    // Eliminar un item del carrito
    @DeleteMapping("/removeItem/{idCart}/{itemId}")
    public ResponseEntity<String> removeItem(
            @PathVariable("idCart") Long idCart,
            @PathVariable("itemId") String itemId) {
        try {
            return cartService.removeItem(idCart, itemId);
        } catch (FeignClientException feignClientException) {
            return ResponseEntity.status(feignClientException.status()).body(feignClientException.contentUTF8());
        }
    }

    // Vaciar carrito completo (NUEVO)
    @DeleteMapping("/clear/{idCart}")
    public ResponseEntity<String> clearCart(@PathVariable("idCart") Long idCart) {
        try {
            return cartService.clearCart(idCart);
        } catch (FeignClientException feignClientException) {
            return ResponseEntity.status(feignClientException.status()).body(feignClientException.contentUTF8());
        }
    }

    // Aplicar cupón de descuento (NUEVO)
    @PostMapping("/applyCoupon/{idCart}/{couponCode}")
    public ResponseEntity<?> applyCoupon(
            @PathVariable("idCart") Long idCart,
            @PathVariable("couponCode") String couponCode) {
        try {
            return cartService.applyCoupon(idCart, couponCode);
        } catch (FeignClientException feignClientException) {
            return ResponseEntity.status(feignClientException.status()).body(feignClientException.contentUTF8());
        }
    }

    // Endpoint legacy - mantener por compatibilidad
    @PostMapping("/insertProduct/{idProduct}/{idCart}")
    public ResponseEntity<String> insertProduct(
            @PathVariable("idProduct") Long idProduct,
            @PathVariable("idCart") Long idCart) {
        try {
            return cartService.insertProduct(idProduct, idCart);
        } catch (FeignClientException feignClientException) {
            return ResponseEntity.status(feignClientException.status()).body(feignClientException.contentUTF8());
        }
    }

    // Endpoint legacy - mantener por compatibilidad
    @DeleteMapping("/deleteProduct/{productName}/{idCart}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable("productName") String productName,
            @PathVariable("idCart") Long idCart) {
        try {
            return cartService.deleteProduct(productName, idCart);
        } catch (FeignClientException feignClientException) {
            return ResponseEntity.status(feignClientException.status()).body(feignClientException.contentUTF8());
        }
    }
}
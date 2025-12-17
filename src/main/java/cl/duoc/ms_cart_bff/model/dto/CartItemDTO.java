package cl.duoc.ms_cart_bff.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class CartItemDTO {

    @JsonProperty(value = "id")
    private String id;

    @JsonProperty(value = "productCode")
    private String productCode;

    @JsonProperty(value = "productName")
    private String productName;

    @JsonProperty(value = "price")
    private Double price;

    @JsonProperty(value = "quantity")
    private Integer quantity;

    @JsonProperty(value = "size")
    private String size;

    @JsonProperty(value = "personalizationMessage")
    private String personalizationMessage;

    @JsonProperty(value = "imageUrl")
    private String imageUrl;

    @JsonProperty(value = "subtotal")
    private Double subtotal;
}
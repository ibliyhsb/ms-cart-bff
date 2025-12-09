package cl.duoc.ms_cart_bff.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AddCartItemRequest {

    @JsonProperty(value = "productCode")
    private String productCode;

    @JsonProperty(value = "quantity")
    private Integer quantity;

    @JsonProperty(value = "size")
    private String size;

    @JsonProperty(value = "personalizationMessage")
    private String personalizationMessage;
}
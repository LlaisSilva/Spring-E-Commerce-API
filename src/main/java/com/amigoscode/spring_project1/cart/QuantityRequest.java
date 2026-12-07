package com.amigoscode.spring_project1.cart;

import jakarta.validation.constraints.Min;

public record QuantityRequest(
        @Min(value=1, message="Quantity must be at least 1")
                              int quantity) {

}

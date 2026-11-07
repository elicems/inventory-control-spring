package com.crud.training.dto;

import com.crud.training.model.Product;
import jakarta.validation.constraints.NotNull;

public record CartItemsRequest(Long productId,
                               @NotNull Integer quantity) {
}

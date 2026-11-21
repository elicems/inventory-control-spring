package com.crud.training.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CartItemsRequest(@NotNull Long productId,
                               @Positive @NotNull Integer quantity) {
}

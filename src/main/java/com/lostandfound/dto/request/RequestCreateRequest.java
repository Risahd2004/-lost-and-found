package com.lostandfound.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RequestCreateRequest {

    @NotNull(message = "Item ID is required")
    private Long itemId;

    private String description;
}

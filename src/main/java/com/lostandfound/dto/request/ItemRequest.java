package com.lostandfound.dto.request;

import com.lostandfound.enums.ItemStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ItemRequest {

    @NotBlank(message = "Item name is required")
    private String name;

    private String description;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Status is required")
    private ItemStatus status;

    private LocalDate dateReported;

    private String imageUrl;
}

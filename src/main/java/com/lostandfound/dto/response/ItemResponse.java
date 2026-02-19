package com.lostandfound.dto.response;

import com.lostandfound.enums.ItemStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemResponse {
    private Long id;
    private String name;
    private String description;
    private String location;
    private ItemStatus status;
    private LocalDate dateReported;
    private String imageUrl;
    private Long reportedById;
    private String reportedByName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

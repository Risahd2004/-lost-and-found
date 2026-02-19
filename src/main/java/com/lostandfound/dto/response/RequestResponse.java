package com.lostandfound.dto.response;

import com.lostandfound.enums.RequestStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestResponse {
    private Long id;
    private Long itemId;
    private String itemName;
    private Long requesterId;
    private String requesterName;
    private Long reviewedById;
    private String reviewedByName;
    private String description;
    private RequestStatus status;
    private String rejectionReason;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

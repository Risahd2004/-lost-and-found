package com.lostandfound.dto.request;

import com.lostandfound.enums.RequestStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RequestReviewRequest {

    @NotNull(message = "Status is required")
    private RequestStatus status;

    private String rejectionReason;
}

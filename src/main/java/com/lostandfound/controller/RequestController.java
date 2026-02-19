package com.lostandfound.controller;

import com.lostandfound.dto.request.RequestCreateRequest;
import com.lostandfound.dto.request.RequestReviewRequest;
import com.lostandfound.dto.response.ApiResponse;
import com.lostandfound.dto.response.RequestResponse;
import com.lostandfound.service.RequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/requests")
@RequiredArgsConstructor
public class RequestController {

    private final RequestService requestService;

    /**
     * POST /api/requests
     * Submit a claim request for an item — authenticated users
     */
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<RequestResponse>> createRequest(
            @Valid @RequestBody RequestCreateRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        log.info("POST /api/requests by {}", userDetails.getUsername());
        RequestResponse response = requestService.createRequest(request, userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Request submitted", response));
    }

    /**
     * GET /api/requests
     * Get all requests — ADMIN or STAFF only
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<List<RequestResponse>>> getAllRequests() {
        log.info("GET /api/requests");
        return ResponseEntity.ok(
                ApiResponse.success("Requests retrieved", requestService.getAllRequests()));
    }

    /**
     * GET /api/requests/{id}
     * Get a request by ID — ADMIN, STAFF, or the requester
     */
    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<RequestResponse>> getRequestById(@PathVariable Long id) {
        log.info("GET /api/requests/{}", id);
        return ResponseEntity.ok(
                ApiResponse.success("Request retrieved", requestService.getRequestById(id)));
    }

    /**
     * GET /api/requests/my
     * Get current user's own requests
     */
    @GetMapping("/my")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<List<RequestResponse>>> getMyRequests(
            @AuthenticationPrincipal UserDetails userDetails) {
        log.info("GET /api/requests/my by {}", userDetails.getUsername());
        List<RequestResponse> requests = requestService.getMyRequests(userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Your requests retrieved", requests));
    }

    /**
     * PATCH /api/requests/{id}/review
     * Approve or reject a request — ADMIN or STAFF only
     */
    @PatchMapping("/{id}/review")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<RequestResponse>> reviewRequest(
            @PathVariable Long id,
            @Valid @RequestBody RequestReviewRequest reviewRequest,
            @AuthenticationPrincipal UserDetails userDetails) {
        log.info("PATCH /api/requests/{}/review by {}", id, userDetails.getUsername());
        RequestResponse response = requestService.reviewRequest(id, reviewRequest, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Request reviewed", response));
    }

    /**
     * DELETE /api/requests/{id}
     * Delete a request — owner, ADMIN, or STAFF
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Void>> deleteRequest(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        log.info("DELETE /api/requests/{} by {}", id, userDetails.getUsername());
        requestService.deleteRequest(id, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Request deleted", null));
    }
}

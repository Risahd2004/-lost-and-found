package com.lostandfound.controller;

import com.lostandfound.dto.request.ItemRequest;
import com.lostandfound.dto.response.ApiResponse;
import com.lostandfound.dto.response.ItemResponse;
import com.lostandfound.enums.ItemStatus;
import com.lostandfound.service.ItemService;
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
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    /**
     * POST /api/items
     * Report a new lost or found item — authenticated users
     */
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<ItemResponse>> createItem(
            @Valid @RequestBody ItemRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        log.info("POST /api/items by {}", userDetails.getUsername());
        ItemResponse item = itemService.createItem(request, userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Item reported successfully", item));
    }

    /**
     * GET /api/items
     * Get all items — public
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ItemResponse>>> getAllItems() {
        log.info("GET /api/items");
        return ResponseEntity.ok(ApiResponse.success("Items retrieved", itemService.getAllItems()));
    }

    /**
     * GET /api/items/{id}
     * Get item by ID — public
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ItemResponse>> getItemById(@PathVariable Long id) {
        log.info("GET /api/items/{}", id);
        return ResponseEntity.ok(ApiResponse.success("Item retrieved", itemService.getItemById(id)));
    }

    /**
     * GET /api/items/status/{status}
     * Filter items by status — public
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<ItemResponse>>> getItemsByStatus(
            @PathVariable ItemStatus status) {
        log.info("GET /api/items/status/{}", status);
        return ResponseEntity.ok(
                ApiResponse.success("Items retrieved", itemService.getItemsByStatus(status)));
    }

    /**
     * GET /api/items/search?keyword=...
     * Search items by name — public
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ItemResponse>>> searchItems(
            @RequestParam String keyword) {
        log.info("GET /api/items/search?keyword={}", keyword);
        return ResponseEntity.ok(
                ApiResponse.success("Search results", itemService.searchItems(keyword)));
    }

    /**
     * PUT /api/items/{id}
     * Update an item — owner, ADMIN, or STAFF
     */
    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<ItemResponse>> updateItem(
            @PathVariable Long id,
            @Valid @RequestBody ItemRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        log.info("PUT /api/items/{} by {}", id, userDetails.getUsername());
        ItemResponse updated = itemService.updateItem(id, request, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Item updated", updated));
    }

    /**
     * DELETE /api/items/{id}
     * Delete an item — owner, ADMIN, or STAFF
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Void>> deleteItem(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        log.info("DELETE /api/items/{} by {}", id, userDetails.getUsername());
        itemService.deleteItem(id, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Item deleted", null));
    }
}

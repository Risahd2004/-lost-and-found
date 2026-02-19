package com.lostandfound.service.impl;

import com.lostandfound.dto.request.ItemRequest;
import com.lostandfound.dto.response.ItemResponse;
import com.lostandfound.entity.Item;
import com.lostandfound.entity.User;
import com.lostandfound.enums.ItemStatus;
import com.lostandfound.enums.UserRole;
import com.lostandfound.exception.BadRequestException;
import com.lostandfound.exception.ResourceNotFoundException;
import com.lostandfound.repository.ItemRepository;
import com.lostandfound.repository.UserRepository;
import com.lostandfound.service.ItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public ItemResponse createItem(ItemRequest request, String reporterEmail) {
        log.info("Creating item '{}' reported by: {}", request.getName(), reporterEmail);
        User reporter = findUserByEmail(reporterEmail);

        Item item = Item.builder()
                .name(request.getName())
                .description(request.getDescription())
                .location(request.getLocation())
                .status(request.getStatus())
                .dateReported(request.getDateReported())
                .imageUrl(request.getImageUrl())
                .reportedBy(reporter)
                .build();

        Item saved = itemRepository.save(item);
        log.info("Item created with id: {}", saved.getId());
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ItemResponse getItemById(Long id) {
        log.info("Fetching item with id: {}", id);
        return toResponse(findItemById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemResponse> getAllItems() {
        log.info("Fetching all items");
        return itemRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemResponse> getItemsByStatus(ItemStatus status) {
        log.info("Fetching items with status: {}", status);
        return itemRepository.findByStatus(status).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemResponse> searchItems(String keyword) {
        log.info("Searching items with keyword: {}", keyword);
        return itemRepository.findByNameContainingIgnoreCase(keyword).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ItemResponse updateItem(Long id, ItemRequest request, String editorEmail) {
        log.info("Updating item id: {} by: {}", id, editorEmail);
        User editor = findUserByEmail(editorEmail);
        Item item = findItemById(id);

        // Only the reporter or ADMIN/STAFF can update
        if (!item.getReportedBy().getId().equals(editor.getId())
                && editor.getRole() == UserRole.USER) {
            throw new BadRequestException("You are not authorized to update this item");
        }

        item.setName(request.getName());
        item.setDescription(request.getDescription());
        item.setLocation(request.getLocation());
        item.setStatus(request.getStatus());
        item.setDateReported(request.getDateReported());
        item.setImageUrl(request.getImageUrl());

        Item saved = itemRepository.save(item);
        log.info("Item updated: {}", saved.getId());
        return toResponse(saved);
    }

    @Override
    @Transactional
    public void deleteItem(Long id, String editorEmail) {
        log.info("Deleting item id: {} by: {}", id, editorEmail);
        User editor = findUserByEmail(editorEmail);
        Item item = findItemById(id);

        if (!item.getReportedBy().getId().equals(editor.getId())
                && editor.getRole() == UserRole.USER) {
            throw new BadRequestException("You are not authorized to delete this item");
        }

        itemRepository.delete(item);
        log.info("Item deleted: {}", id);
    }

    private Item findItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));
    }

    private User findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
    }

    private ItemResponse toResponse(Item item) {
        return ItemResponse.builder()
                .id(item.getId())
                .name(item.getName())
                .description(item.getDescription())
                .location(item.getLocation())
                .status(item.getStatus())
                .dateReported(item.getDateReported())
                .imageUrl(item.getImageUrl())
                .reportedById(item.getReportedBy().getId())
                .reportedByName(item.getReportedBy().getFullName())
                .createdAt(item.getCreatedAt())
                .updatedAt(item.getUpdatedAt())
                .build();
    }
}

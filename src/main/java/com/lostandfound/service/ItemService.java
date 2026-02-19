package com.lostandfound.service;

import com.lostandfound.dto.request.ItemRequest;
import com.lostandfound.dto.response.ItemResponse;
import com.lostandfound.enums.ItemStatus;

import java.util.List;

public interface ItemService {
    ItemResponse createItem(ItemRequest request, String reporterEmail);
    ItemResponse getItemById(Long id);
    List<ItemResponse> getAllItems();
    List<ItemResponse> getItemsByStatus(ItemStatus status);
    List<ItemResponse> searchItems(String keyword);
    ItemResponse updateItem(Long id, ItemRequest request, String editorEmail);
    void deleteItem(Long id, String editorEmail);
}

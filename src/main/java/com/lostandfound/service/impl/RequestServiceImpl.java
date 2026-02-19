package com.lostandfound.service.impl;

import com.lostandfound.dto.request.RequestCreateRequest;
import com.lostandfound.dto.request.RequestReviewRequest;
import com.lostandfound.dto.response.RequestResponse;
import com.lostandfound.entity.Item;
import com.lostandfound.entity.Request;
import com.lostandfound.entity.User;
import com.lostandfound.enums.ItemStatus;
import com.lostandfound.enums.RequestStatus;
import com.lostandfound.enums.UserRole;
import com.lostandfound.exception.BadRequestException;
import com.lostandfound.exception.ResourceNotFoundException;
import com.lostandfound.repository.ItemRepository;
import com.lostandfound.repository.RequestRepository;
import com.lostandfound.repository.UserRepository;
import com.lostandfound.service.RequestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class RequestServiceImpl implements RequestService {

    private final RequestRepository requestRepository;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public RequestResponse createRequest(RequestCreateRequest dto, String requesterEmail) {
        log.info("Creating claim request for item {} by {}", dto.getItemId(), requesterEmail);
        User requester = findUserByEmail(requesterEmail);
        Item item = findItemById(dto.getItemId());

        if (item.getStatus() == ItemStatus.CLAIMED) {
            throw new BadRequestException("This item has already been claimed");
        }

        if (requestRepository.existsByRequesterAndItem(requester, item)) {
            throw new BadRequestException("You have already submitted a request for this item");
        }

        Request request = Request.builder()
                .item(item)
                .requester(requester)
                .description(dto.getDescription())
                .status(RequestStatus.PENDING)
                .build();

        Request saved = requestRepository.save(request);
        log.info("Request created with id: {}", saved.getId());
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public RequestResponse getRequestById(Long id) {
        log.info("Fetching request id: {}", id);
        return toResponse(findRequestById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RequestResponse> getAllRequests() {
        log.info("Fetching all requests");
        return requestRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RequestResponse> getMyRequests(String email) {
        log.info("Fetching requests for user: {}", email);
        User user = findUserByEmail(email);
        return requestRepository.findByRequester(user).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public RequestResponse reviewRequest(Long id, RequestReviewRequest dto, String reviewerEmail) {
        log.info("Reviewing request id: {} by: {}", id, reviewerEmail);
        User reviewer = findUserByEmail(reviewerEmail);

        if (reviewer.getRole() == UserRole.USER) {
            throw new BadRequestException("Only ADMIN or STAFF can review requests");
        }

        Request request = findRequestById(id);

        if (request.getStatus() != RequestStatus.PENDING) {
            throw new BadRequestException("Request has already been reviewed");
        }

        request.setStatus(dto.getStatus());
        request.setReviewedBy(reviewer);

        if (dto.getStatus() == RequestStatus.REJECTED) {
            request.setRejectionReason(dto.getRejectionReason());
        }

        if (dto.getStatus() == RequestStatus.APPROVED) {
            request.getItem().setStatus(ItemStatus.CLAIMED);
            itemRepository.save(request.getItem());
            log.info("Item {} marked as CLAIMED", request.getItem().getId());
        }

        requestRepository.save(request);
        log.info("Request {} updated to status: {}", id, dto.getStatus());
        return toResponse(request);
    }

    @Override
    @Transactional
    public void deleteRequest(Long id, String email) {
        log.info("Deleting request id: {} by: {}", id, email);
        User user = findUserByEmail(email);
        Request request = findRequestById(id);

        boolean isOwner = request.getRequester().getId().equals(user.getId());
        boolean isAdminOrStaff = user.getRole() != UserRole.USER;

        if (!isOwner && !isAdminOrStaff) {
            throw new BadRequestException("You are not authorized to delete this request");
        }

        requestRepository.delete(request);
        log.info("Request deleted: {}", id);
    }

    private Request findRequestById(Long id) {
        return requestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Request not found with id: " + id));
    }

    private Item findItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));
    }

    private User findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
    }

    private RequestResponse toResponse(Request request) {
        return RequestResponse.builder()
                .id(request.getId())
                .itemId(request.getItem().getId())
                .itemName(request.getItem().getName())
                .requesterId(request.getRequester().getId())
                .requesterName(request.getRequester().getFullName())
                .reviewedById(request.getReviewedBy() != null ? request.getReviewedBy().getId() : null)
                .reviewedByName(request.getReviewedBy() != null ? request.getReviewedBy().getFullName() : null)
                .description(request.getDescription())
                .status(request.getStatus())
                .rejectionReason(request.getRejectionReason())
                .createdAt(request.getCreatedAt())
                .updatedAt(request.getUpdatedAt())
                .build();
    }
}

package com.lostandfound.service;

import com.lostandfound.dto.request.RequestCreateRequest;
import com.lostandfound.dto.request.RequestReviewRequest;
import com.lostandfound.dto.response.RequestResponse;

import java.util.List;

public interface RequestService {
    RequestResponse createRequest(RequestCreateRequest request, String requesterEmail);
    RequestResponse getRequestById(Long id);
    List<RequestResponse> getAllRequests();
    List<RequestResponse> getMyRequests(String email);
    RequestResponse reviewRequest(Long id, RequestReviewRequest reviewRequest, String reviewerEmail);
    void deleteRequest(Long id, String email);
}

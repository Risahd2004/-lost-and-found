package com.lostandfound.service;

import com.lostandfound.dto.request.SignInRequest;
import com.lostandfound.dto.request.SignUpRequest;
import com.lostandfound.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse signUp(SignUpRequest request);
    AuthResponse signIn(SignInRequest request);
}

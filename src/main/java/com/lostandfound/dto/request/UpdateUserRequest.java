package com.lostandfound.dto.request;

import com.lostandfound.enums.UserRole;
import lombok.Data;

@Data
public class UpdateUserRequest {
    private String fullName;
    private String contactNumber;
    private UserRole role;
}

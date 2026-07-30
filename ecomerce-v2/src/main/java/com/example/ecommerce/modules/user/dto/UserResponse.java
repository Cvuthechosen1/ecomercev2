package com.example.ecommerce.modules.user.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private String fullName;
    private String phone;
    private String avatar;
    private String status;
    private Set<String> roles; // Chỉ trả về danh sách tên Role (ví dụ: ["ROLE_USER"])
    private LocalDateTime createdAt;
}
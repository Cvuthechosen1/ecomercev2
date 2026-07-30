package com.example.ecommerce.modules.user.service;

import com.example.ecommerce.modules.user.dto.RegisterRequest;
import com.example.ecommerce.modules.user.dto.UserResponse;
import com.example.ecommerce.modules.user.entity.Role;
import com.example.ecommerce.modules.user.entity.User;
import com.example.ecommerce.modules.user.repository.RoleRepository;
import com.example.ecommerce.modules.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    // Bỏ comment dòng dưới nếu đã thêm Spring Security vào pom.xml
    // private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserResponse register(RegisterRequest request) {
        // 1. Kiểm tra username đã tồn tại chưa
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username đã được sử dụng!");
        }

        // 2. Kiểm tra email đã tồn tại chưa
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng!");
        }

        // 3. Lấy Role mặc định (ROLE_USER), nếu chưa có thì tạo mới
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(
                        Role.builder()
                                .name("ROLE_USER")
                                .description("Default user role")
                                .build()
                ));

        // 4. Tạo đối tượng User
        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                // Tạm thời để nguyên pass nếu chưa config Spring Security PasswordEncoder
                // Khi có Spring Security thì đổi thành: passwordEncoder.encode(request.getPassword())
                .password(request.getPassword())
                .fullName(request.getFullName())
                .roles(Collections.singleton(userRole))
                .status(User.UserStatus.ACTIVE)
                .build();

        // 5. Lưu vào DB
        User savedUser = userRepository.save(user);

        // 6. Map sang UserResponse để trả về
        return mapToUserResponse(savedUser);
    }

    @Override
    public UserResponse getProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));
        return mapToUserResponse(user);
    }

    // Helper method để convert Entity -> Response DTO
    private UserResponse mapToUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .phone(user.getPhone())
                .avatar(user.getAvatar())
                .status(user.getStatus().name())
                .roles(user.getRoles().stream()
                        .map(Role::getName)
                        .collect(Collectors.toSet()))
                .createdAt(user.getCreatedAt())
                .build();
    }
}
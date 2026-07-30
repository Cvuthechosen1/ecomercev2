package com.example.ecommerce.modules.user.repository;

import com.example.ecommerce.modules.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Tìm user theo username
    Optional<User> findByUsername(String username);

    // Tìm user theo email (dùng cho Login bằng Email)
    Optional<User> findByEmail(String email);

    // Tìm user theo username HOẶC email (dùng cho Login hỗ trợ cả 2)
    Optional<User> findByUsernameOrEmail(String username, String email);

    // Kiểm tra trùng lặp khi đăng ký
    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);
}
package com.example.ecommerce.modules.user.repository;

import com.example.ecommerce.modules.user.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    // Tìm Role theo tên (VD: "ROLE_USER")
    Optional<Role> findByName(String name);
}

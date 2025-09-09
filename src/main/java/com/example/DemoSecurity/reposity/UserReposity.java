package com.example.DemoSecurity.reposity;

import com.example.DemoSecurity.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserReposity extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsername(String name);



}

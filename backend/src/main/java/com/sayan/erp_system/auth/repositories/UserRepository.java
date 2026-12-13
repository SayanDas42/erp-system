package com.sayan.erp_system.auth.repositories;

import com.sayan.erp_system.auth.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

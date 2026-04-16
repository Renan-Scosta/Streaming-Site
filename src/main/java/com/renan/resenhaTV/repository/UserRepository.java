package com.renan.resenhaTV.repository;

import com.renan.resenhaTV.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

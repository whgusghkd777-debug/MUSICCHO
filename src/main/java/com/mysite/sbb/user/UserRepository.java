package com.mysite.sbb.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<SiteUser, Long> {
    // 반드시 findByUsername (U가 대문자) 이어야 합니다!
    Optional<SiteUser> findByUsername(String username);
}
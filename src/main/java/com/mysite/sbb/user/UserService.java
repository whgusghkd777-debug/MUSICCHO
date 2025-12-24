package com.mysite.sbb.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public SiteUser create(String username, String email, String password) {
        SiteUser user = new SiteUser();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        
        // [수정 포인트] 시큐리티가 인식할 수 있도록 ROLE_ 접두사가 포함된 값을 세팅합니다.
        // UserService.java 수정
if ("admin".equals(username)) {
    user.setRole(UserRole.ADMIN); // enum 객체 그대로 저장
} else {
    user.setRole(UserRole.USER);
}
        
        this.userRepository.save(user);
        return user;
    }

    // [추가] 유저 조회를 위한 메서드 (나중에 공유 기능 등에서 필요함)
    public SiteUser getUser(String username) {
        Optional<SiteUser> siteUser = this.userRepository.findByUsername(username);
        if (siteUser.isPresent()) {
            return siteUser.get();
        } else {
            return null;
        }
    }
}
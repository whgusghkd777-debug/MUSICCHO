package com.mysite.sbb;

import com.mysite.sbb.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserService userService;

    @Override
    public void run(String... args) throws Exception {
        // [수정 포인트] 파라미터 개수를 3개로 맞추고 순서를 (ID, 이메일, 비밀번호)로 변경
        try {
            userService.create("admin", "admin@local.com", "1234");
            System.out.println("관리자 계정(admin)이 생성되었습니다.");
        } catch (Exception e) {
            System.out.println("관리자 계정이 이미 존재합니다.");
        }
    }
}
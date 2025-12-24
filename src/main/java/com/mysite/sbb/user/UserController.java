package com.mysite.sbb.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequiredArgsConstructor
@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/signup")
    public String signup() {
        return "signup_form"; // signup_form.html 파일을 보여줌
    }

    @PostMapping("/signup")
public String signup(String username, String nickname, String password) {
    // 만약 서비스의 create 메서드가 (ID, 이메일, 비번) 순서라면 
    // 임시로 nickname을 이메일 자리에 넣거나 서비스 메서드를 수정해야 합니다.
    userService.create(username, nickname, password); 
    return "redirect:/"; 
}
}
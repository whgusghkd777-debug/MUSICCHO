package com.mysite.sbb;

import com.mysite.sbb.music.MusicService; 
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor 
public class MainController {

    private final MusicService musicService;

    @GetMapping("/")
    public String index() {
        return "index"; // src/main/resources/templates/index.html 호출
    }

    // 관리자만 음악을 삭제할 수 있는 API
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping("/music/delete/{id}")
    public ResponseEntity<Void> deleteMusic(@PathVariable("id") Long id) {
        // [수정] 서비스의 delete 메서드를 호출하도록 변경
        this.musicService.delete(id); 
        return ResponseEntity.ok().build();
    }
}
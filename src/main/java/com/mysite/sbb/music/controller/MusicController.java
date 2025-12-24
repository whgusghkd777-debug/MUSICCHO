package com.mysite.sbb.music.controller;

import com.mysite.sbb.music.Music;
import com.mysite.sbb.music.MusicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/music")
@RequiredArgsConstructor
public class MusicController {

    private final MusicRepository musicRepository;

    // 음악 목록 가져오기 (GET)
    @GetMapping("/list")
    public List<Music> getMusicList() {
        return musicRepository.findAll();
    }

    // 새로운 음악 저장하기 (POST)
    @PostMapping("/share")
    public Music shareMusic(@RequestBody Music music) {
        // 프론트에서 보낸 JSON 데이터를 Music 객체로 받아 DB에 저장합니다.
        return musicRepository.save(music);
    }
}
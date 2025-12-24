package com.mysite.sbb.music;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MusicService {
    private final MusicRepository musicRepository;

    // 이 메서드가 없어서 컨트롤러에서 에러가 났던 것입니다. 반드시 추가하세요!
    public void delete(Long id) {
       this.musicRepository.deleteById(id);
    }
    
    // 기존 list, create 메서드 등은 그대로 유지...
    public void create(String title, String url, String description, String type, String artist) {
    Music m = new Music();
    m.setTitle(title);
    m.setUrl(url);
    m.setDescription(description);
    m.setType(type);
    m.setArtist(artist);
    this.musicRepository.save(m);
    }
}
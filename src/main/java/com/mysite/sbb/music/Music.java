package com.mysite.sbb.music;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Music {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String artist;
    private String url;
    private String description;
    
    // [이 부분이 없어서 에러가 난 것입니다!]
    private String type; 
}
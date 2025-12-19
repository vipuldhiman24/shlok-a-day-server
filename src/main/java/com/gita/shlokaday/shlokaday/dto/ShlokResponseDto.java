package com.gita.shlokaday.shlokaday.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ShlokResponseDto {

    private Long id;
    private int chapterNumber;
    private int verseNumber;

    private String sanskritText;
    private String transliteration;

//    private String englishTranslation;
    private String hindiMeaning;
    private String englishMeaning;
//
//    private String englishSummary;
//    private String hindiSummary;

    private String keywords;
}

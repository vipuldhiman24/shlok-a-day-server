package com.gita.shlokaday.shlokaday.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "shlok")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shlok {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "chapter_number", nullable = false)
    private int chapterNumber;

    @Column(name = "verse_number", nullable = false)
    private int verseNumber;

    @Column(name = "sanskrit_text", columnDefinition = "TEXT", nullable = false)
    private String sanskritText;

    @Column(columnDefinition = "TEXT")
    private String transliteration;
//
//    @Column(name = "english_translation", columnDefinition = "TEXT")
//    private String englishTranslation;

    @Column(name = "hindi_meaning", columnDefinition = "TEXT")
    private String hindiMeaning;

    @Column(name = "english_meaning", columnDefinition = "TEXT")
    private String englishMeaning;
//
//    @Column(name = "english_summary", columnDefinition = "TEXT")
//    private String englishSummary;
//
//    @Column(name = "hindi_summary", columnDefinition = "TEXT")
//    private String hindiSummary;

    @Column(length = 500)
    private String keywords;

    @Column(name = "is_daily_quote")
    private boolean dailyQuote;

    @Column(name = "last_shown_date")
    private LocalDateTime lastShownDate;
}

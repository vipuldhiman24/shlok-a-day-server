package com.gita.shlokaday.shlokaday.service;

import com.gita.shlokaday.shlokaday.dto.ShlokResponseDto;
import com.gita.shlokaday.shlokaday.entity.Shlok;
import com.gita.shlokaday.shlokaday.exception.ResourceNotFoundException;
import com.gita.shlokaday.shlokaday.repository.ShlokRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ShlokService {

    private final ShlokRepository shlokRepository;

    public ShlokResponseDto getById(Long id) {
        Shlok shlok = shlokRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shlok not found with id: " + id));
        return mapToDto(shlok);
    }

    public ShlokResponseDto getDailyShlok() {
        Shlok shlok = shlokRepository.findRandomShlok();

        if (shlok == null) {
            throw new ResourceNotFoundException("No shloks available");
        }

        shlok.setDailyQuote(true);
        shlok.setLastShownDate(LocalDateTime.now());
        shlokRepository.save(shlok);

        return mapToDto(shlok);
    }

    private ShlokResponseDto mapToDto(Shlok s) {
        return ShlokResponseDto.builder()
                .id(s.getId())
                .chapterNumber(s.getChapterNumber())
                .verseNumber(s.getVerseNumber())
                .sanskritText(s.getSanskritText())
                .transliteration(s.getTransliteration())
//                .englishTranslation(s.getEnglishTranslation())
                .hindiMeaning(s.getHindiMeaning())
                .englishMeaning(s.getEnglishMeaning())
//                .englishSummary(s.getEnglishSummary())
//                .hindiSummary(s.getHindiSummary())
                .keywords(s.getKeywords())
                .build();
    }
}

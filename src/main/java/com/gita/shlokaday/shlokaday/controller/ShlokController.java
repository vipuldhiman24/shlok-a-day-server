package com.gita.shlokaday.shlokaday.controller;

import com.gita.shlokaday.shlokaday.dto.ShlokResponseDto;
import com.gita.shlokaday.shlokaday.service.ShlokService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shloks")
@RequiredArgsConstructor
public class ShlokController {

    private final ShlokService shlokService;

    @GetMapping("/{id}")
    public ResponseEntity<ShlokResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(shlokService.getById(id));
    }

    @GetMapping("/daily")
    public ResponseEntity<ShlokResponseDto> getDailyShlok() {
        return ResponseEntity.ok(shlokService.getDailyShlok());
    }
}

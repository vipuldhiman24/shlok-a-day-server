package com.gita.shlokaday.shlokaday.repository;

import com.gita.shlokaday.shlokaday.entity.Shlok;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ShlokRepository extends JpaRepository<Shlok, Long> {

    @Query(value = "SELECT * FROM shlok ORDER BY RANDOM() LIMIT 1", nativeQuery = true)
    Shlok findRandomShlok();
}

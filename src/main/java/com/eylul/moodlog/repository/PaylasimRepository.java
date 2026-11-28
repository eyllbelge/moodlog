package com.eylul.moodlog.repository;

import com.eylul.moodlog.model.Paylasim;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaylasimRepository extends JpaRepository<Paylasim, Long> {

    List<Paylasim> findByDuygu(String duygu);
}
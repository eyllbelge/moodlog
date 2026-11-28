package com.eylul.moodlog.service;

import com.eylul.moodlog.model.Paylasim;
import com.eylul.moodlog.repository.PaylasimRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaylasimService {

    private final PaylasimRepository repository;

    public PaylasimService(PaylasimRepository repository) {
        this.repository = repository;
    }

    public Paylasim kaydet(Paylasim paylasim) {
        return repository.save(paylasim);
    }

    public List<Paylasim> hepsiniGetir() {
        return repository.findAll();
    }

    public List<Paylasim> duyguyaGoreGetir(String duygu) {
        return repository.findByDuygu(duygu);
    }
}
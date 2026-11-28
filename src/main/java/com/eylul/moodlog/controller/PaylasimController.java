package com.eylul.moodlog.controller;

import com.eylul.moodlog.model.Paylasim;
import com.eylul.moodlog.service.PaylasimService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paylasimlar")
public class PaylasimController {

    private final PaylasimService service;

    public PaylasimController(PaylasimService service) {
        this.service = service;
    }

    // POST /api/paylasimlar -> yeni paylasim ekler
    @PostMapping
    public Paylasim ekle(@RequestBody Paylasim paylasim) {
        return service.kaydet(paylasim);
    }

    // GET /api/paylasimlar -> tum paylasimlari getirir
    @GetMapping
    public List<Paylasim> hepsi() {
        return service.hepsiniGetir();
    }

    // GET /api/paylasimlar/Kaygili -> o duygudakileri getirir
    @GetMapping("/{duygu}")
    public List<Paylasim> duyguyaGore(@PathVariable String duygu) {
        return service.duyguyaGoreGetir(duygu);
    }
}
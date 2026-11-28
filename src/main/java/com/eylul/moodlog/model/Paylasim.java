package com.eylul.moodlog.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Paylasim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String takmaAd;
    private String duygu;
    private String mesaj;
    private LocalDateTime tarih = LocalDateTime.now();

    public Long getId() { return id; }

    public String getTakmaAd() { return takmaAd; }
    public void setTakmaAd(String takmaAd) { this.takmaAd = takmaAd; }

    public String getDuygu() { return duygu; }
    public void setDuygu(String duygu) { this.duygu = duygu; }

    public String getMesaj() { return mesaj; }
    public void setMesaj(String mesaj) { this.mesaj = mesaj; }

    public LocalDateTime getTarih() { return tarih; }
}
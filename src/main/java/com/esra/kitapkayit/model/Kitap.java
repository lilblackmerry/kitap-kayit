package com.esra.kitapkayit.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

// Model katmani: H2 veritabanindaki KITAP tablosuna karsilik gelir.
@Entity
public class Kitap {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Kitap adi bos olamaz")
    private String ad;

    @NotBlank(message = "Yazar bos olamaz")
    private String yazar;

    @Min(value = 0, message = "Yil 0'dan kucuk olamaz")
    @Max(value = 2100, message = "Yil 2100'den buyuk olamaz")
    private Integer yayinYili;

    private LocalDateTime eklenmeTarihi;

    public Kitap() {
    }

    public Kitap(String ad, String yazar, Integer yayinYili) {
        this.ad = ad;
        this.yazar = yazar;
        this.yayinYili = yayinYili;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getYazar() { return yazar; }
    public void setYazar(String yazar) { this.yazar = yazar; }

    public Integer getYayinYili() { return yayinYili; }
    public void setYayinYili(Integer yayinYili) { this.yayinYili = yayinYili; }

    public LocalDateTime getEklenmeTarihi() { return eklenmeTarihi; }
    public void setEklenmeTarihi(LocalDateTime eklenmeTarihi) { this.eklenmeTarihi = eklenmeTarihi; }
}

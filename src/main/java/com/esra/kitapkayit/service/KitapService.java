package com.esra.kitapkayit.service;

import com.esra.kitapkayit.model.Kitap;
import com.esra.kitapkayit.repository.KitapRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

// Service katmani: is kurallari burada. Controller veritabanini dogrudan bilmez.
@Service
public class KitapService {

    private final KitapRepository kitapRepository;

    // Constructor injection: Spring, KitapRepository nesnesini otomatik verir.
    public KitapService(KitapRepository kitapRepository) {
        this.kitapRepository = kitapRepository;
    }

    public List<Kitap> tumKitaplar() {
        return kitapRepository.findAll();
    }

    public Kitap kitapGetir(Long id) {
        return kitapRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Kitap bulunamadi: " + id));
    }

    public List<Kitap> yazaraGoreAra(String yazar) {
        return kitapRepository.findByYazarContainingIgnoreCase(yazar);
    }

    public Kitap kaydet(Kitap kitap) {
        kitap.setId(null); // yeni kayit oldugu icin id'yi veritabani versin
        kitap.setAd(kitap.getAd().trim());
        kitap.setYazar(kitap.getYazar().trim());
        kitap.setEklenmeTarihi(LocalDateTime.now());
        return kitapRepository.save(kitap);
    }

    public void sil(Long id) {
        if (!kitapRepository.existsById(id)) {
            throw new NoSuchElementException("Kitap bulunamadi: " + id);
        }
        kitapRepository.deleteById(id);
    }
}

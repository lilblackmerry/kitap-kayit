package com.esra.kitapkayit.controller;

import com.esra.kitapkayit.model.Kitap;
import com.esra.kitapkayit.service.KitapService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

// Controller katmani: HTTP isteklerini karsilar, JSON dondurur.
@RestController
@RequestMapping("/api/kitaplar")
public class KitapController {

    private final KitapService kitapService;

    public KitapController(KitapService kitapService) {
        this.kitapService = kitapService;
    }

    // GET /api/kitaplar            -> tum kitaplar
    // GET /api/kitaplar?yazar=orhan -> yazara gore arama
    @GetMapping
    public List<Kitap> listele(@RequestParam(required = false) String yazar) {
        if (yazar != null && !yazar.isBlank()) {
            return kitapService.yazaraGoreAra(yazar);
        }
        return kitapService.tumKitaplar();
    }

    // GET /api/kitaplar/1
    @GetMapping("/{id}")
    public Kitap getir(@PathVariable Long id) {
        return kitapService.kitapGetir(id);
    }

    // POST /api/kitaplar  (govde: JSON)
    @PostMapping
    public ResponseEntity<Kitap> ekle(@Valid @RequestBody Kitap kitap) {
        Kitap kaydedilen = kitapService.kaydet(kitap);
        return ResponseEntity.status(HttpStatus.CREATED).body(kaydedilen);
    }

    // DELETE /api/kitaplar/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> sil(@PathVariable Long id) {
        kitapService.sil(id);
        return ResponseEntity.noContent().build();
    }

    // Kitap bulunamazsa 404 dondur
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String, String>> bulunamadi(NoSuchElementException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("hata", e.getMessage()));
    }

    // Dogrulama hatasi olursa 400 ve hangi alanin hatali oldugunu dondur
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> gecersizVeri(MethodArgumentNotValidException e) {
        Map<String, String> hatalar = new HashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(h -> hatalar.put(h.getField(), h.getDefaultMessage()));
        return ResponseEntity.badRequest().body(hatalar);
    }
}

package com.esra.kitapkayit.repository;

import com.esra.kitapkayit.model.Kitap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Repository katmani: veritabanina erisim.
// JpaRepository sayesinde save, findAll, findById, deleteById gibi metotlar hazir gelir.
@Repository
public interface KitapRepository extends JpaRepository<Kitap, Long> {

    // Metot adindan sorgu turetilir: SELECT * FROM kitap WHERE yazar LIKE %?% (buyuk/kucuk harf duyarsiz)
    List<Kitap> findByYazarContainingIgnoreCase(String yazar);
}

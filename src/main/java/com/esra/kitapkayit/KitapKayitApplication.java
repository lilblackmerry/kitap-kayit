package com.esra.kitapkayit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Uygulamanin baslangic noktasi.
// @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
@SpringBootApplication
public class KitapKayitApplication {

    public static void main(String[] args) {
        SpringApplication.run(KitapKayitApplication.class, args);
    }
}

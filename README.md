# Kitap Kayıt Uygulaması (Spring Boot + H2)

Spring Boot ile geliştirilmiş, gömülü H2 veritabanına kitap kaydeden ve kayıtlı kitapları okuyan basit bir uygulama.

## Kullanılan teknolojiler
- Java 17 (OpenJDK)
- Spring Boot 3.5.7 (Maven)
- Spring Web, Spring Data JPA, Validation, H2 Database, DevTools

## Çalıştırma
```bash
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```
Sonra tarayıcıda: http://localhost:8080

H2 konsolu: http://localhost:8080/h2-console
(JDBC URL: `jdbc:h2:file:./data/kitapdb`, kullanıcı: `sa`, şifre boş)

## REST uç noktaları
| Metot | Adres | Açıklama |
|---|---|---|
| GET | /api/kitaplar | Tüm kitapları listeler |
| GET | /api/kitaplar?yazar=ali | Yazara göre arar |
| GET | /api/kitaplar/{id} | Tek kitap getirir |
| POST | /api/kitaplar | Yeni kitap kaydeder (JSON) |
| DELETE | /api/kitaplar/{id} | Kitabı siler |

Örnek POST gövdesi:
```json
{ "ad": "Kürk Mantolu Madonna", "yazar": "Sabahattin Ali", "yayinYili": 1943 }
```

## Katmanlı mimari
```
controller/KitapController   -> HTTP isteklerini karşılar
service/KitapService         -> İş kuralları
repository/KitapRepository   -> Veritabanı erişimi (JpaRepository)
model/Kitap                  -> Entity (KITAP tablosu)
```

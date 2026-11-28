# 💛 Duygudaş (MoodLog)

Kullanıcıların o gün hissettikleri duyguyu takma adla paylaşabildiği ve
aynı duyguyu hisseden diğer kişileri görebildiği basit bir Spring Boot uygulaması.

## Özellikler
- Takma ad, duygu ve isteğe bağlı mesaj ile paylaşım yapma
- "Şu an sen dahil X kişi mutlu hissediyor" mesajı
- Paylaşımları listeleme ve duyguya göre filtreleme
- Veriler H2 veritabanında (dosya tabanlı) kalıcı olarak saklanır

## Kullanılan Teknolojiler
- Java 21
- Spring Boot 4.2.0 (Spring Web, Spring Data JPA, H2 Database, DevTools)
- Maven
- HTML, CSS, JavaScript

## Proje Yapısı
```
src/main/java/com/eylul/moodlog
├── controller/PaylasimController.java
├── service/PaylasimService.java
├── repository/PaylasimRepository.java
├── model/Paylasim.java
└── MoodlogApplication.java

src/main/resources
├── static/index.html
└── application.properties
```

## Çalıştırma
Windows:
```
mvnw.cmd spring-boot:run
```
Ardından tarayıcıda **http://localhost:8080** adresine gidin.

H2 konsolu: **http://localhost:8080/h2-console**
(JDBC URL: `jdbc:h2:file:./data/moodlog`, kullanıcı: `sa`, şifre: boş)

## REST API
| Yöntem | Adres | Açıklama |
|---|---|---|
| GET | `/api/paylasimlar` | Tüm paylaşımları getirir |
| POST | `/api/paylasimlar` | Yeni paylaşım ekler |
| GET | `/api/paylasimlar/{duygu}` | Belirli duygudaki paylaşımları getirir |

Örnek POST gövdesi:
```json
{ "takmaAd": "eylul", "duygu": "Mutlu", "mesaj": "Bugün güzel bir gün." }
```

## Geliştirici
Eylül Belge — İzmir Ekonomi Üniversitesi, Bilgisayar Programcılığı
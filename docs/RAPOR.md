# Selenium + Cucumber UI Test Projesi

**Öğrenci:** [AD SOYAD]  
**Öğrenci No:** [ÖĞRENCİ NO]  
**Test edilen uygulama:** https://www.saucedemo.com/

## Kullanılan yapı

- Java 17, Maven, Selenium WebDriver 4.27 ve Cucumber 7.18
- Page Object Model: `LoginPage`, `ProductsPage`, `CartPage`, `CheckoutPage`
- JUnit Platform üzerinden `CucumberTestRunner`
- Her senaryoda yeni tarayıcı; başarısız senaryoda rapora ve `target/screenshots` klasörüne ekran görüntüsü
- GitHub Actions üzerinde headless Chrome

## Senaryolar

| ID | Feature | Senaryo | Beklenen | Sonuç |
|---|---|---|---|---|
| UI-01 | Giriş | Geçerli kullanıcı | Ürünler sayfası açılır | Geçti |
| UI-02 | Giriş | Kilitli kullanıcı | Kilitli kullanıcı mesajı | Geçti |
| UI-03 | Giriş | Yanlış parola | Kullanıcı/parola hatası | Geçti |
| UI-04 | Giriş | Boş kullanıcı adı | Zorunlu alan hatası | Geçti |
| UI-05 | Sepet | Ürünü ekle ve görüntüle | Rozet 1, ürün sepette | Geçti |
| UI-06 | Sepet | Ürünü çıkar | Sepet boş | Geçti |
| UI-07 | Ödeme | Posta kodunu boş bırak | Doğrulama hatası | Geçti |
| UI-08 | Ödeme | Geçerli bilgiler | Sipariş onayı | Geçti |

## Çalıştırma sonucu

21 Kasım 2026 tarihinde Chrome 157 ile headless çalıştırmada **8 test, 0 hata, 0 başarısızlık**
sonucu alınmıştır. HTML raporu Maven çalıştırmasından sonra `target/cucumber-report.html` altında
üretilir.

![Cucumber raporu](img/cucumber-report.png)

## Çalıştırma

```bash
mvn test
```

Görünür tarayıcı için `mvn test -Dheadless=false` kullanılabilir. Ortam Chrome'u otomatik
bulamazsa README'deki `browser.binary` veya `remote.url` seçenekleri kullanılabilir.

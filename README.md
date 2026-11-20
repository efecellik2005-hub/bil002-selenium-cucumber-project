# SauceDemo Selenium + Cucumber Testleri

Bu proje `https://www.saucedemo.com` uygulamasının giriş, ürün, sepet ve ödeme akışlarını Java 17,
Selenium WebDriver 4, Cucumber ve JUnit 5 ile test eder. Site; demo hesapları sunduğu, CAPTCHA veya gerçek
ödeme istemediği ve otomasyon eğitimi için kararlı eleman kimlikleri kullandığı için seçildi.

## Kapsam

- Geçerli ve geçersiz girişler (Scenario Outline)
- Ürünü sepete ekleme ve çıkarma
- Sepetten ödeme formuna geçiş
- Ödeme formu doğrulaması ve başarılı sipariş
- Page Object Model: `LoginPage`, `ProductsPage`, `CartPage`, `CheckoutPage`
- `WebDriverWait` ile açık bekleme; `Thread.sleep` yok
- Başarısız senaryoda `target/screenshots` altına ekran görüntüsü

## Çalıştırma

```bash
mvn test
```

Chrome otomatik bulunamazsa ikili dosya yolu ayrıca verilebilir:

```powershell
mvn test "-Dbrowser.binary=C:\Program Files\Google\Chrome\Application\chrome.exe"
```

Selenium Grid veya önceden başlatılmış bir ChromeDriver da kullanılabilir:

```powershell
mvn test -Dremote.url=http://127.0.0.1:9515
```

Varsayılan mod headless'tır. Tarayıcıyı görünür açmak için:

```bash
mvn test -Dheadless=false
```

Rapor `target/cucumber-report.html` konumunda oluşur. Chrome veya Chromium kurulu olmalıdır; sürücüyü
Selenium Manager otomatik yönetir.

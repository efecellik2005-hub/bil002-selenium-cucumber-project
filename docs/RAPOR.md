# BIL 002 Dönem Projesi Test Raporu - Kısım 2

**Öğrenci Adı:** Efe Çelik

**Öğrenci No:** 23010903102

**Tarih:** 21 Kasım 2026

**Kısım 1 Repo URL:** https://github.com/efecellik2005-hub/bil002-bankaccount-project

**Kısım 2 Repo URL:** https://github.com/efecellik2005-hub/bil002-selenium-cucumber-project

## K2.1 Seçilen Uygulama

**Site:** https://www.saucedemo.com/

SauceDemo; herkese açık demo hesapları, kararlı `data-test`/`id` seçicileri, CAPTCHA içermemesi ve
gerçek ödeme istemeden uçtan uca e-ticaret akışı sunması nedeniyle seçildi.

Test edilen işlevler giriş, ürün listeleme, sepete ekleme/çıkarma, ödeme formu doğrulaması ve sipariş
tamamlamadır. Böylece giriş, ürünler, sepet ve ödeme olmak üzere ikiden fazla sayfa sınanmıştır.

## K2.2 Senaryo Tablosu

| ID | Feature | Senaryo | Tür | Outline? | Beklenen | Sonuç |
|---|---|---|---|---|---|---|
| UI-01 | `giris.feature` | Geçerli kullanıcı giriş yapar | Pozitif | Hayır | Ürünler sayfası açılır | Geçti |
| UI-02 | `giris.feature` | Kilitli kullanıcı | Negatif | Evet | Kilitli kullanıcı mesajı | Geçti |
| UI-03 | `giris.feature` | Yanlış parola | Negatif | Evet | Kullanıcı/parola hatası | Geçti |
| UI-04 | `giris.feature` | Boş kullanıcı adı | Negatif | Evet | Zorunlu alan hatası | Geçti |
| UI-05 | `sepet_ve_odeme.feature` | Ürünü ekle ve görüntüle | Pozitif | Hayır | Rozet 1 ve ürün sepette | Geçti |
| UI-06 | `sepet_ve_odeme.feature` | Ürünü çıkar | Pozitif | Hayır | Sepet boş | Geçti |
| UI-07 | `sepet_ve_odeme.feature` | Posta kodunu boş bırak | Negatif | Hayır | Doğrulama hatası | Geçti |
| UI-08 | `sepet_ve_odeme.feature` | Geçerli bilgilerle sipariş | Pozitif | Hayır | Sipariş onayı | Geçti |

İki feature dosyasında toplam sekiz çalıştırılabilir senaryo/örnek vardır. `giris.feature` içindeki
geçersiz giriş `Senaryo Taslağı` üç Examples satırıyla veri güdümlü çalışır. Her senaryo en az bir
JUnit doğrulamasıyla tamamlanır.

## K2.3 Page Object Model Yapısı

| Page sınıfı | Sorumluluk |
|---|---|
| `LoginPage` | Giriş sayfasını açma, kullanıcı adı/parola gönderme, giriş hatasını okuma |
| `ProductsPage` | Ürünler sayfasını doğrulama, ürünü sepete ekleme, sepet rozetini ve bağlantısını yönetme |
| `CartPage` | Sepetteki ürünü okuma, ürünü çıkarma, sepet boşluğunu ve ödeme geçişini yönetme |
| `CheckoutPage` | Müşteri bilgilerini doldurma, form hatasını okuma, siparişi bitirme ve onayı okuma |
| `BasePage` | Ortak `WebDriverWait`, görünürlük ve tıklanabilirlik beklemeleri |

Locator'lar yalnızca page sınıflarında tutulur. `SauceDemoSteps` doğrudan `findElement(...)` çağırmaz;
iş dilindeki adımları page nesnelerinin davranış metotlarına yönlendirir.

## K2.4 Bekleme Stratejisi

`BasePage`, 10 saniyelik `WebDriverWait` kullanır. Metin okunmadan önce
`visibilityOfElementLocated`, tıklama öncesinde `elementToBeClickable` koşulu beklenir. Projede
`Thread.sleep` yoktur. Bu yaklaşım, sayfanın ağ ve tarayıcı hızına göre değişen yüklenme süresini sabit
beklemeye bağlamadan testleri kararlı tutar.

## K2.5 Karşılaşılan Sorunlar ve Çözümler

| Sorun | Çözüm |
|---|---|
| Dinamik yüklenen ürün/sepet öğeleri ve stale element | Tıklama öğeyi yenilerse locator yeniden çözülerek işlem tekrarlanır; URL ve görünmezlik koşulları beklenir. |
| Kırılgan CSS sınıfları | SauceDemo'nun kararlı `data-test` ve `id` nitelikleri tercih edildi. |
| Yerel ve CI tarayıcı farkı | Varsayılan headless çalışma, `browser.binary` ve `remote.url` seçenekleri eklendi. |
| Hata anında kanıt kaybı | Cucumber `@After` kancası başarısız senaryoda rapora ve `target/screenshots` altına görüntü ekler. |

## K2.6 Çalıştırma Sonucu

21 Kasım 2026 tarihinde Chrome 158 ile headless çalıştırmada **8 test, 0 hata, 0 başarısızlık** sonucu
alındı. HTML raporu `target/cucumber-report.html` altında üretildi. CI tarafında bekleme kararlılığı
düzeltmeleri `4351433` commit'iyle doğrulandı; [GitHub Actions çalışması](https://github.com/efecellik2005-hub/bil002-selenium-cucumber-project/actions/runs/47673854626)
yeşil tamamlandı.

![Cucumber raporu](img/cucumber-report.png)

Yerel çalıştırma:

```bash
mvn test
```

Görünür tarayıcı için `mvn test -Dheadless=false` kullanılabilir. GitHub Actions iş akışı her push ve
pull request'te headless Chrome ile aynı komutu çalıştırır ve Cucumber raporunu artifact olarak yükler.

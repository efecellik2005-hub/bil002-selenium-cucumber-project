# language: tr
Özellik: SauceDemo kullanıcı girişi

  Senaryo: Geçerli kullanıcı giriş yapar
    Diyelim ki SauceDemo giriş sayfasındayım
    Eğer ki "standard_user" kullanıcı adı ve "secret_sauce" şifresiyle giriş yaparım
    O zaman ürünler sayfası açılmalı

  Senaryo taslağı: Geçersiz bilgiler reddedilir
    Diyelim ki SauceDemo giriş sayfasındayım
    Eğer ki "<kullanici>" kullanıcı adı ve "<sifre>" şifresiyle giriş yaparım
    O zaman "<mesaj>" giriş hatası görünmeli

    Örnekler:
      | kullanici       | sifre        | mesaj                                                   |
      | locked_out_user | secret_sauce | Sorry, this user has been locked out                    |
      | standard_user   | yanlis       | Username and password do not match any user             |
      |                  | secret_sauce | Username is required                                    |

# language: tr
Özellik: Sepet ve ödeme akışı

  Geçmiş:
    Diyelim ki geçerli kullanıcıyla ürünler sayfasındayım

  Senaryo: Ürün sepete eklenir ve görüntülenir
    Eğer ki Sauce Labs Backpack ürününü sepete eklerim
    O zaman sepet rozeti 1 olmalı
    Eğer ki sepeti açarım
    O zaman sepette "Sauce Labs Backpack" ürünü görünmeli

  Senaryo: Ürün sepetten çıkarılır
    Eğer ki Sauce Labs Backpack ürününü sepete eklerim
    Ve sepeti açarım
    Ve ürünü sepetten çıkarırım
    O zaman sepet boş olmalı

  Senaryo: Posta kodu boş bırakılırsa ödeme ilerlemez
    Eğer ki Sauce Labs Backpack ürününü sepete eklerim
    Ve sepeti açarım
    Ve ödeme adımına geçerim
    Ve ad "Efe" soyad "Çelik" posta kodu "" girerim
    O zaman "Postal Code is required" ödeme hatası görünmeli

  Senaryo: Geçerli bilgilerle sipariş tamamlanır
    Eğer ki Sauce Labs Backpack ürününü sepete eklerim
    Ve sepeti açarım
    Ve ödeme adımına geçerim
    Ve ad "Efe" soyad "Çelik" posta kodu "54000" girerim
    Ve siparişi tamamlarım
    O zaman "Thank you for your order!" onay mesajı görünmeli

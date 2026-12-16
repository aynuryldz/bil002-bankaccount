Feature: Hesap Durum Geçişleri
  Müşteri banka hesabının durumunu değiştirmek istiyor

  # R-5.1, R-5.2
  Scenario: Aktif hesabın dondurulması
    Given 1000 TL bakiyeli ACTIVE bir banka hesabı mevcut
    When müşteri hesabı dondurur
    Then hesap durumu FROZEN ve bakiye 1000 TL olur

  # R-6.1, R-6.2
  Scenario: Dondurulmuş hesabın aktifleştirilmesi
    Given 1000 TL bakiyeli FROZEN bir banka hesabı mevcut
    When müşteri dondurmayı kaldırır
    Then hesap durumu ACTIVE ve bakiye 1000 TL olur

  # R-7.1, R-7.2, R-7.3
  Scenario: Sıfır bakiyeli hesabın kapatılması
    Given 0 TL bakiyeli ACTIVE bir banka hesabı mevcut
    When müşteri hesabı kapatır
    Then hesap durumu CLOSED ve bakiye 0 TL olur

  # R-7.2, G-4 - H-06
  @hata
  Scenario: Bakiyeli hesabın kapatılmasının reddedilmesi
    Given 1000 TL bakiyeli ACTIVE bir banka hesabı mevcut
    When müşteri hesabı kapatmayı dener
    Then bakiyeli hesabın kapatılması reddedilir ve hesap değişmez
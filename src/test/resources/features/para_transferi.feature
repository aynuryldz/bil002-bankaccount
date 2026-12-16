Feature: Para Transferi
  Müşteri iki banka hesabı arasında para transferi yapmak istiyor

  # R-4.6
  Scenario: İki aktif hesap arasında başarılı transfer
    Given transfer için kaynak hesapta 1000 TL ve hedef hesapta 500 TL mevcut
    When müşteri hedef hesaba 300 TL transfer eder
    Then kaynak hesap bakiyesi 700 TL, hedef hesap bakiyesi 800 TL olur

  # R-4.5, G-4, G-5
  Scenario: Yetersiz bakiye nedeniyle transferin reddedilmesi
    Given transfer için kaynak hesapta 1000 TL ve hedef hesapta 500 TL mevcut
    When müşteri hedef hesaba 1200 TL transfer etmeyi dener
    Then yetersiz bakiye nedeniyle transfer reddedilir ve hesaplar değişmez

  # R-4.3, G-4, G-5 - H-04
  @hata
  Scenario: Dondurulmuş hedef hesaba transfer
    Given transfer için kaynak hesapta 1000 TL ve hedef hesapta 500 TL mevcut
    And hedef hesap dondurulur
    When müşteri hedef hesaba 300 TL transfer etmeyi dener
    Then dondurulmuş hedef nedeniyle transfer reddedilir ve hesaplar değişmez
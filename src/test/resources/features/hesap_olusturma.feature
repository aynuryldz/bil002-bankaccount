Feature: Hesap Oluşturma
  Müşteri yeni bir banka hesabı açmak istiyor

  # R-1.2, R-1.4, R-1.6, R-1.7
  Scenario Outline: <hesapTuru> türünde geçerli hesap oluşturma
    Given müşteri yeni bir banka hesabı açmak ister
    When müşteri <hesapTuru> türünde 1000 TL ile hesap açar
    Then yeni hesabın türü <hesapTuru>, bakiyesi 1000 TL ve durumu ACTIVE olur
    And hesap açılışı için işlem kaydı oluşmaz

    Examples:
      | hesapTuru |
      | STANDARD  |
      | PREMIUM   |

  # R-1.2
  Scenario: Geçersiz türle hesap oluşturma
    Given müşteri yeni bir banka hesabı açmak ister
    When müşteri GOLD türünde 1000 TL ile hesap açmayı dener
    Then hesap açma isteği reddedilir

  # R-1.4 -H-09
  @hata
  Scenario: Negatif bakiye ile hesap oluşturma
    Given müşteri yeni bir banka hesabı açmak ister
    When müşteri STANDARD türünde -100 TL ile hesap açmayı dener
    Then hesap açma isteği reddedilir
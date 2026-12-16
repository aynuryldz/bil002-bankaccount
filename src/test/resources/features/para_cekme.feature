Feature: Para Çekme İşlemi
  Müşteri banka hesabından para çekmek istiyor

  # R-3.6, R-3.7
  Scenario Outline: Geçerli miktarda para çekme
    Given para çekilecek <hesapTuru> hesapta 1000 TL mevcut
    When müşteri 300 TL para çeker
    Then hesapta kalan tutar 700 TL olur
    And çekim işlem geçmişinde görünür

    Examples:
      | hesapTuru |
      | STANDARD  |
      | PREMIUM   |

  # R-3.4, G-4
  Scenario: Yetersiz bakiye ile para çekme
    Given para çekilecek STANDARD hesapta 1000 TL mevcut
    When müşteri 1200 TL çekmeyi dener
    Then yetersiz bakiye nedeniyle çekim reddedilir ve bakiye değişmez

  # R-3.3, G-4 - H-10
  @hata
  Scenario: Dondurulmuş hesaptan para çekme
    Given para çekilecek STANDARD hesapta 1000 TL mevcut
    And hesap dondurulur
    When müşteri 300 TL çekmeyi dener
    Then dondurulmuş hesap nedeniyle çekim reddedilir ve bakiye değişmez
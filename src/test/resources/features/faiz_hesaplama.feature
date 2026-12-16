Feature: Faiz Hesaplama
  Müşteri banka hesabına aylık faiz uygulanmasını istiyor

  # R-8.2, R-8.3, R-8.4 - H-08
  @hata
  Scenario Outline: <hesapTuru> hesabın aylık faizinin hesaplanması
    Given faiz uygulanacak <hesapTuru> hesapta 1000 TL mevcut
    When müşteri aylık faiz uygulanmasını ister
    Then faiz sonrası bakiye <beklenenBakiye> TL olur

    Examples:
      | hesapTuru | beklenenBakiye |
      | STANDARD  | 1002.50        |
      | PREMIUM   | 1004.17        |

  # R-8.2, R-8.3, R-8.4, R-8.5
  Scenario: Tam tutarda faizin hesaplanması ve kaydedilmesi
    Given faiz uygulanacak STANDARD hesapta 12000 TL mevcut
    When müşteri aylık faiz uygulanmasını ister
    Then faiz sonrası bakiye 12030 TL olur
    And faiz işlem geçmişinde 30 TL olarak görünür

  # R-8.1, G-4
  Scenario: Dondurulmuş hesaba faiz uygulanmasının reddedilmesi
    Given faiz uygulanacak STANDARD hesapta 1000 TL mevcut
    And faiz işlemi öncesinde hesap dondurulur
    When müşteri faiz uygulamayı dener
    Then faiz işlemi reddedilir ve hesap değişmez
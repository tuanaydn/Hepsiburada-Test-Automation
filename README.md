# Hepsiburada UI otomasyonu

Bu proje, Gauge ve Selenium ile aşağıdaki canlı kullanıcı akışını doğrular:
giriş, `bilgisayar` araması, ikinci görsel satırın birinci sütunundaki ürünü açma, ürünü
detay sayfasından sepete ekleme, açılan penceredeki **Sepete git** düğmesiyle sepete
geçme, ürünü sepette doğrulama ve testin eklediği ürünü kaldırarak sepeti önceki
durumuna döndürme. Assertion kapsamı başarılı giriş, arama sonuçlarının gelmesi ve
kaydedilen ürünün sepette görünmesiyle sınırlıdır.

## Ön koşullar

- Java SDK 11 veya üzeri
- Maven
- Gauge ve Gauge Java eklentisi
- Google Chrome
- Yalnızca bu test için ayrılmış bir Hepsiburada hesabı

Kimlik bilgileri paylaşılan veya Git tarafından izlenen dosyalara yazılmaz.
Çalıştırmadan önce `HB_EMAIL` ve `HB_PASSWORD` değişkenlerini işletim sistemi,
IDE Run Configuration veya CI secret yönetimi üzerinden tanımlayın. Yerel
geliştirmede `.env.example` dosyasını `.env.local` adıyla kopyalayıp değerleri
orada tanımlanabilir; `.env.local` Git tarafından yok sayılır.

İsteğe bağlı ayarlar:

| Değişken | Varsayılan | Açıklama |
|---|---:|---|
| `HB_BASE_URL` | `https://www.hepsiburada.com` | Test edilen ana adres |
| `HB_HEADLESS` | `false` | Chrome'u headless çalıştırır |
| `HB_TIMEOUT_SECONDS` | `25` | Açık beklemelerin üst sınırı |
| `HB_TYPING_DELAY_MS` | `60` | Karakterler arasındaki kontrollü gecikme |

## Çalıştırma

`HB_EMAIL` ve `HB_PASSWORD` işletim sistemi ortam değişkenleri IntelliJ
başlatılmadan önce tanımlanmış olmalıdır. Değişkenleri IntelliJ açıkken
tanımladıysanız IDE'yi yeniden başlatın. Alternatif olarak `.env.local`
kullanıldığında spec üzerindeki geçici Gauge Play konfigürasyonları da kimlikleri
doğrudan proje kökünden okuyabilir.

`ScenarioState.java` çalıştırılacak sınıf değildir; yalnızca senaryo sırasında
seçilen ürün ve sepet bilgisini saklar. Gauge adımları
`HepsiburadaSteps.java` içinden otomatik çağırır.

## Test mimarisi

`specs/hepsiburada-shopping.spec` iş akışını ve arayüzde görülen alanları,
`specs/concepts/hepsiburada.cpt` ise bu akışı oluşturan tekrar kullanılabilir
adımları anlatır. `HepsiburadaSteps.java`, Gauge cümlelerini ilgili iş akışına
bağlayan ince katmandır.

Page Object sınıfları yalnızca sayfaya özgü iş akışlarını içerir. CSS, XPath ve
ID locator'ları `HepsiburadaLocators.java` içinde arayüz bölgesine göre merkezi
olarak yönetilir. Bekleme, kontrollü yazma ve tıklama gibi bütün ortak Selenium
eylemleri `BasePage.java` içindedir. Standart tıklama öğeyi görünür alana
ortalayabilir; giriş formunun gönderiminde kullanılan kaydırmasız tıklama ise
mevcut scroll konumunu korur.

## Güvenli hata davranışı

Bot Tespiti ve CAPTCHA Davranışı: Hepsiburada tarafından N1E2 giriş hatası, CAPTCHA veya ek bir güvenlik doğrulaması tetiklenirse, senaryo bu engelleri aşmaya çalışmadan güvenli şekilde sonlanır. Bu durumda test hesabı standart bir Chrome tarayıcısında manuel olarak doğrulanmalı; hesap veya servis kaynaklı problem giderilmeden sepet akışları koşturulmamalıdır.
Gizlilik ve Raporlama Güvenliği: Testin başarısız olması durumunda alınan ekran görüntülerinde hassas giriş alanları (e-posta/şifre) otomatik olarak temizlenir. Güvenli tarayıcı ekran görüntüsü üretilemediği senaryolarda masaüstü görüntüsü yerine rapora nötr bir hata görseli eklenir.
Tarayıcı Yapılandırması: Chrome oturumu, otomasyon bilgi çubuğunu ve standart WebDriver bayraklarını minimum seviyede tutacak başlangıç argümanlarıyla açılır. Sahte User-Agent tanımları yapılmaz; anti-bot mekanizmalarını manipüle etmeye yönelik adımlardan kaçınılır.
Senaryo İçi Bekleme, Shadow DOM ve UI Aksiyon Kuralları
Çerez Yönetimi (Shadow DOM Desteği): Ana sayfa açıldığında #hb-accept-all tanımlayıcılı çerez onay butonu kısa süreli Explicit Wait ile taranır ve diğer aksiyonlardan önce tıklanır. Efilli kütüphanesinin butonu Shadow DOM içine alması ihtimaline karşın element Shadow Root üzerinden de aranır. Giriş sayfasına yönlenildiğinde aynı kontrol tekrarlanır.
Stabilite Beklemeleri:
E-posta ve şifre girişinden sonra "Giriş yap" butonuna tıklanmadan önce 1 saniyelik stabilizasyon süresi tanınır ve buton kaydırma yapılmadan tetiklenir.
Başarılı giriş sonrası "Hesabım" alanına tekrar odaklanılmaz; doğrudan arama kutusuna tıklanır ve bilgisayar ifadesi yazılmadan önce 1 saniye beklenir.
Arama sonuçları listelendiğinde kaydırma öncesinde ve hedef ürün ekrana odaklandıktan sonra 1'er saniyelik bekleme uygulanır.
Ürün Detay ve Sepet Akışı:
Ürün detay sayfasının DOM yapısı oturduktan ve ilgili buton 2 saniye stabil kaldıktan sonra "Sepete ekle" aksiyonu gerçekleştirilir.
Tıklama sonrası açılan modal penceredeki lazy-load yüklenen "Sepete git" butonunun hazır olması için maksimum 45 saniyeye kadar dinamik bekleme yapılır; üst menüye kaydırma yapılmadan doğrudan bu buton üzerinden sepete gidilir.
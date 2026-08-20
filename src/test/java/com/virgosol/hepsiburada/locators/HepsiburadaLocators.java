package com.virgosol.hepsiburada.locators;

import org.openqa.selenium.By;

import java.util.List;

/**
 * Hepsiburada arayüzünde kullanılan tüm Selenium locator'larının merkezi kaydıdır.
 *
 * <p>Locator'lar Page Object sınıflarına göre değil, arayüzde temsil ettikleri
 * bölgeye göre gruplanır. Böylece aynı arama alanı veya giriş alanı birden fazla
 * akışta kullanıldığında sadece burada tanımlanır.</p>
 */
public final class HepsiburadaLocators {
    private HepsiburadaLocators() {
        throw new UnsupportedOperationException("Locator kayıt sınıfı örneklenemez.");
    }

    public static final class Common {
        public static final By PAGE_BODY = By.tagName("body");
        public static final List<By> COOKIE_ACCEPT_CONTROLS = List.of(
                By.id("hb-accept-all"),
                By.id("onetrust-accept-btn-handler"),
                By.cssSelector("button[data-test-id='cookie-consent-accept']"),
                By.cssSelector("button[aria-label='Tüm çerezleri kabul et']"),
                By.cssSelector("input[type='button'][value='Kabul Et']"),
                By.xpath(
                        "//*[self::button or self::a or @role='button']["
                                + "normalize-space()='Tümünü kabul et' "
                                + "or normalize-space()='Tümünü Kabul Et' "
                                + "or normalize-space()='Kabul et' "
                                + "or normalize-space()='Kabul Et' "
                                + "or normalize-space()='Tüm Çerezleri Kabul Et']"
                )
        );

        private Common() {
        }
    }

    public static final class Header {
        public static final By ACCOUNT = By.id("myAccount");
        public static final By ACCOUNT_CONTROL = By.cssSelector(
                "#myAccount [data-test-id='account']"
        );
        public static final By LOGIN_LINK = By.id("login");
        public static final By AUTHENTICATED_ACCOUNT_LINK = By.cssSelector(
                "#myAccount a[href*='hesabim'],"
                        + "#myAccount a[href*='siparis'],"
                        + "#myAccount a[href*='account'],"
                        + "#myAccount #logout"
        );

        private Header() {
        }
    }

    public static final class Authentication {
        public static final By EMAIL_INPUT = By.id("txtUserName");
        public static final By PASSWORD_INPUT = By.id("txtPassword");
        public static final By LOGIN_BUTTON = By.id("btnLogin");
        public static final List<By> SECURITY_CHALLENGES = List.of(
                By.cssSelector("[data-test-id*='captcha']"),
                By.cssSelector("iframe[src*='captcha']"),
                By.xpath("//*[contains(normalize-space(.), 'Güvenlik doğrulaması')]"),
                By.xpath("//*[contains(normalize-space(.), 'doğrulama kodu')]")
        );
        public static final List<By> LOGIN_ERRORS = List.of(
                By.xpath(
                        "//*[contains(normalize-space(.), 'Hata Kodu:') "
                                + "and not(.//*[contains(normalize-space(.), 'Hata Kodu:')])]"
                ),
                By.xpath("//*[normalize-space()='Beklenmeyen bir hata oluştu.']"),
                By.cssSelector("[role='alert']"),
                By.cssSelector("[data-test-id*='error']"),
                By.cssSelector("[class*='errorMessage'], [class*='alert']")
        );

        private Authentication() {
        }
    }

    public static final class Search {
        public static final By SEARCH_REGION = By.cssSelector(
                "div[role='search'][aria-label='Site İçi Arama']"
        );
        public static final By SEARCH_INPUT = By.cssSelector(
                "input[data-test-id='search-bar-input']"
        );
        public static final By SEARCH_HEADER = By.cssSelector(
                "h1[data-test-id='header-h1']"
        );
        public static final By RESULT_GRID_CARDS = By.cssSelector(
                "main ul[id='1'] > li"
        );

        private Search() {
        }
    }

    public static final class ProductDetail {
        public static final By ADD_TO_CART = By.cssSelector(
                "button[data-test-id='addToCart'],"
                        + "[data-test-id='add-to-cart'] button,"
                        + "button#addToCart,"
                        + "button[data-test-id='add-to-cart']"
        );
        public static final By ADD_TO_CART_TEXT = By.xpath(
                "//button[normalize-space()='Sepete ekle' "
                        + "or normalize-space()='Sepete Ekle' "
                        + "or .//*[normalize-space()='Sepete ekle'] "
                        + "or .//*[normalize-space()='Sepete Ekle']]"
        );
        public static final By GO_TO_CART_TEXT = By.xpath(
                "//*[normalize-space(.)='Sepete git' "
                        + "and not(.//*[normalize-space(.)='Sepete git'])]"
        );
        public static final By GO_TO_CART_TEST_ID = By.cssSelector(
                "[data-test-id='go-to-cart'],"
                        + "[data-test-id='goToCart']"
        );

        private ProductDetail() {
        }
    }

    public static final class Cart {
        public static final By CART_COUNT = By.cssSelector(
                "#basket-item-count, #cartItemCount"
        );
        public static final By CART_LIVE_REGION = By.cssSelector(
                "[aria-live='polite'][aria-busy]"
        );
        public static final By PRODUCT_LINKS = By.cssSelector(
                "li[class*='basket_items_'] [class*='product_name_'] a[href],"
                        + "li[class*='basket_items_'] a[href*='-p-'],"
                        + "[class*='basket_item_'] [class*='product_name_'] a[href],"
                        + "[data-test-id='cart-item'] a[href*='-p-'],"
                        + "[data-test-id='product-item'] a[href*='-p-'],"
                        + "[data-test-id*='basket-item'] a[href*='-p-']"
        );
        public static final By CART_ITEMS = By.cssSelector(
                "li[class*='basket_items_'],"
                        + "[class*='basket_item_'],"
                        + "[data-test-id='cart-item'],"
                        + "[data-test-id='product-item'],"
                        + "[data-test-id*='basket-item'],"
                        + "main [class*='CartItem'],"
                        + "main [class*='cartItem'],"
                        + "main [class*='product_item']"
        );
        public static final By EMPTY_CART = By.cssSelector(
                "[data-test-id='empty-cart'],"
                        + "[data-test-id='empty-basket'],"
                        + "[class*='EmptyCart'],"
                        + "[class*='emptyCart']"
        );
        public static final By DECREASE_WITHIN_CART_ITEM = By.cssSelector(
                "a[aria-label='Ürünü Azalt'],"
                        + "button[aria-label='Ürünü Azalt'],"
                        + "a[aria-label*='Azalt'],"
                        + "button[aria-label*='Azalt']"
        );
        public static final By REMOVE_WITHIN_CART_ITEM = By.cssSelector(
                "a[aria-label='Sepetten Çıkar'],"
                        + "button[aria-label='Sepetten Çıkar'],"
                        + "a[class*='trash_button_'],"
                        + "button[class*='trash_button_']"
        );
        public static final By CONFIRM_REMOVE = By.xpath(
                "//button[contains(@class, 'favoritesButton_') "
                        + "and @kind='secondary' and normalize-space()='Sil']"
                        + " | //*[@role='dialog']//*[self::button or self::a]["
                        + "normalize-space()='Sil' or "
                        + "normalize-space()='Ürünü sil' or "
                        + "normalize-space()='Evet, sil' or "
                        + "normalize-space()='Evet']"
                        + " | //*[contains(@class, 'favoritesContainer_')]"
                        + "//*[self::button or self::a][normalize-space()='Sil']"
        );

        private Cart() {
        }
    }
}

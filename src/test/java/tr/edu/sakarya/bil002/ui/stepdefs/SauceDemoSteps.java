package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Locale;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.CartPage;
import tr.edu.sakarya.bil002.ui.pages.CheckoutPage;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.pages.ProductsPage;
import tr.edu.sakarya.bil002.ui.support.DriverManager;

public class SauceDemoSteps {

    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @Given("SauceDemo giriş sayfasındayım")
    public void girisSayfasi() {
        loginPage = new LoginPage(DriverManager.get());
        loginPage.open();
    }

    @When("{string} kullanıcı adı ve {string} şifresiyle giriş yaparım")
    public void girisYap(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("ürünler sayfası açılmalı")
    public void urunlerAcildi() {
        productsPage = new ProductsPage(DriverManager.get());
        assertTrue(productsPage.isOpen());
    }

    @Then("{string} giriş hatası görünmeli")
    public void girisHatasi(String expected) {
        assertTrue(loginPage.errorMessage().contains(expected));
    }

    @Given("geçerli kullanıcıyla ürünler sayfasındayım")
    public void urunlerSayfasindayim() {
        loginPage = new LoginPage(DriverManager.get());
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(DriverManager.get());
        assertTrue(productsPage.isOpen());
    }

    @When("Sauce Labs Backpack ürününü sepete eklerim")
    public void urunuEkle() {
        productsPage.addBackpack();
    }

    @Then("sepet rozeti {int} olmalı")
    public void sepetSayisi(int expected) {
        assertEquals(expected, productsPage.cartCount());
    }

    @When("sepeti açarım")
    public void sepetiAc() {
        productsPage.openCart();
        cartPage = new CartPage(DriverManager.get());
    }

    @Then("sepette {string} ürünü görünmeli")
    public void sepetteUrun(String expected) {
        assertEquals(expected, cartPage.itemName());
    }

    @When("ürünü sepetten çıkarırım")
    public void urunuCikar() {
        cartPage.removeBackpack();
    }

    @Then("sepet boş olmalı")
    public void sepetBos() {
        assertTrue(cartPage.isEmpty());
    }

    @When("ödeme adımına geçerim")
    public void odemeyeGec() {
        cartPage.checkout();
        checkoutPage = new CheckoutPage(DriverManager.get());
    }

    @When("ad {string} soyad {string} posta kodu {string} girerim")
    public void adresBilgileri(String firstName, String lastName, String postalCode) {
        checkoutPage.fill(firstName, lastName, postalCode);
    }

    @Then("{string} ödeme hatası görünmeli")
    public void odemeHatasi(String expected) {
        String actual = checkoutPage.errorMessage();
        assertTrue(actual.toLowerCase(Locale.ROOT).contains(expected.toLowerCase(Locale.ROOT)));
    }

    @When("siparişi tamamlarım")
    public void siparisiTamamla() {
        checkoutPage.finish();
    }

    @Then("{string} onay mesajı görünmeli")
    public void siparisOnayi(String expected) {
        assertEquals(expected, checkoutPage.completionMessage());
    }
}

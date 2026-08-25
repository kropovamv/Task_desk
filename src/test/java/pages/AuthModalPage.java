package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.sleep;

public class AuthModalPage extends BasePage {

    // === ЛОКАТОРЫ ДЛЯ ОТКРЫТИЯ МОДАЛЬНОГО ОКНА ===
    private final SelenideElement loginButton = findByXpath("//button[contains(text(), 'Вход и регистрация')]");

    // === ЛОКАТОРЫ ДЛЯ ВХОДА ===
    private final SelenideElement emailInput = findByCss("input[name='email']");
    private final SelenideElement passwordInput = findByCss("input[name='password']");
    private final SelenideElement submitLoginButton = findByXpath("//button[contains(text(), 'Войти')]");

    // === ЛОКАТОРЫ ДЛЯ РЕГИСТРАЦИИ ===
    private final SelenideElement registerTabButton = findByXpath("//button[contains(text(), 'Нет аккаунта')]");
    private final SelenideElement registerEmailInput = findByCss("input[name='email']");
    private final SelenideElement registerPasswordInput = findByCss("input[name='password']");
    private final SelenideElement registerConfirmPasswordInput = findByCss("input[name='submitPassword']");
    private final SelenideElement createAccountButton = findByXpath("//button[contains(text(), 'Создать аккаунт')]");

    // === МЕТОДЫ ДЛЯ ОТКРЫТИЯ ===
    public void openAuthModal() {
        System.out.println("Opening auth modal...");
        loginButton.shouldBe(visible);
        loginButton.click();
        sleep(500);
        emailInput.shouldBe(visible);
        System.out.println("Auth modal opened");
    }

    // === МЕТОДЫ ДЛЯ ВХОДА ===
    public void enterEmail(String email) {
        System.out.println("Entering email: " + email);
        emailInput.shouldBe(visible);
        emailInput.click();
        emailInput.clear();
        emailInput.val(email);
        System.out.println("Email entered");
    }

    public void enterPassword(String password) {
        System.out.println("Entering password: " + password);
        passwordInput.shouldBe(visible);
        passwordInput.click();
        passwordInput.clear();
        passwordInput.val(password);
        System.out.println("Password entered");
    }

    public void clickLogin() {
        System.out.println("Clicking login button...");
        submitLoginButton.shouldBe(visible);
        submitLoginButton.click();
        sleep(1000);
        System.out.println("Login button clicked");
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
        sleep(1000);
    }

    // === МЕТОДЫ ДЛЯ РЕГИСТРАЦИИ ===
    public void clickRegisterTab() {
        registerTabButton.shouldBe(visible);
        registerTabButton.click();
        sleep(500);
        registerConfirmPasswordInput.shouldBe(visible);
    }

    public void enterRegisterEmail(String email) {
        registerEmailInput.shouldBe(visible);
        registerEmailInput.val(email);
    }

    public void enterRegisterPassword(String password) {
        registerPasswordInput.shouldBe(visible);
        registerPasswordInput.val(password);
    }

    public void enterRegisterConfirmPassword(String confirmPassword) {
        registerConfirmPasswordInput.shouldBe(visible);
        registerConfirmPasswordInput.val(confirmPassword);
    }

    public void clickCreateAccount() {
        createAccountButton.click();
        sleep(1000);
    }

    public void registerUser(String email, String password) {
        clickRegisterTab();
        enterRegisterEmail(email);
        enterRegisterPassword(password);
        enterRegisterConfirmPassword(password);
        clickCreateAccount();
    }
}
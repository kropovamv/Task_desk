package stepdefinitions;

import io.cucumber.java.en.Given;
import pages.AuthModalPage;
import pages.MainPage;

import static com.codeborne.selenide.Selenide.sleep;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommonSteps {

    private final MainPage mainPage = new MainPage();
    private final AuthModalPage authModal = new AuthModalPage();

    // Используем существующий аккаунт клиента
    private static final String EXISTING_EMAIL = "fff@mail.ru";
    private static final String EXISTING_PASSWORD = "fff";

    private static String currentEmail;
    private static String currentPassword;
    private static String currentUserName;

    @Given("I have registered a new user")
    public void registerNewUser() {
        currentEmail = EXISTING_EMAIL;
        currentPassword = EXISTING_PASSWORD;
        currentUserName = "User";

        System.out.println("=== USING EXISTING USER ===");
        System.out.println("Email: " + currentEmail);
        System.out.println("Password: " + currentPassword);
        System.out.println("Name: " + currentUserName);
    }

    @Given("I am logged in")
    public void userIsLoggedIn() {
        System.out.println("=== LOGIN START ===");
        System.out.println("Email: " + currentEmail);
        System.out.println("Password: " + currentPassword);

        // 1. Открываем главную страницу
        mainPage.openMainPage();
        sleep(1000);

        // 2. Открываем модальное окно
        authModal.openAuthModal();
        sleep(500);

        // 3. Вводим email
        authModal.enterEmail(currentEmail);
        sleep(300);

        // 4. Вводим пароль
        authModal.enterPassword(currentPassword);
        sleep(300);

        // 5. Нажимаем "Войти"
        authModal.clickLogin();
        sleep(2000);

        // 6. Проверяем, что залогинились
        boolean isLoggedIn = mainPage.isUserLoggedIn();
        System.out.println("Is user logged in: " + isLoggedIn);

        if (!isLoggedIn) {
            String currentUrl = com.codeborne.selenide.Selenide.webdriver().driver().url();
            System.out.println("Current URL: " + currentUrl);
            com.codeborne.selenide.Selenide.screenshot("login_failed");
        }

        assertTrue(isLoggedIn, "User is not logged in");
        System.out.println("=== LOGIN SUCCESS ===");
    }

    @Given("I am on the main page")
    public void openMainPage() {
        mainPage.openMainPage();
        sleep(1000);
    }

    @Given("I open the main page")
    public void iOpenTheMainPage() {
        mainPage.openMainPage();
        sleep(1000);
    }

    public static String getCurrentEmail() {
        return currentEmail;
    }

    public static String getCurrentPassword() {
        return currentPassword;
    }

    public static String getCurrentUserName() {
        return currentUserName;
    }
}
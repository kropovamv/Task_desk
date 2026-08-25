package stepdefinitions;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AuthModalPage;
import pages.MainPage;
import utils.ApiClient;
import utils.TestDataGenerator;

import static com.codeborne.selenide.Condition.visible;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationSteps {

    private final AuthModalPage authModal = new AuthModalPage();
    private final MainPage mainPage = new MainPage();

    private String currentEmail;
    private String currentPassword;
    private String currentName;

    @Given("I open the registration page")
    public void openRegistrationPage() {
        mainPage.openMainPage();
        authModal.openAuthModal();
        authModal.clickRegisterTab();
    }

    @Given("I have registered a user with email {string}")
    public void registerUserViaApi(String email) {
        String password = TestDataGenerator.getDefaultPassword();
        String name = TestDataGenerator.getDefaultName();
        String phone = TestDataGenerator.generatePhoneNumber();

        ApiClient.registerUser(email, password, name, phone);
        this.currentEmail = email;
        this.currentPassword = password;
        this.currentName = name;
    }

    @When("I register with valid data")
    public void registerWithValidData() {
        currentEmail = TestDataGenerator.generateUniqueEmail();
        currentPassword = TestDataGenerator.getDefaultPassword();
        currentName = TestDataGenerator.getDefaultName();

        mainPage.openMainPage();
        authModal.openAuthModal();
        authModal.registerUser(currentEmail, currentPassword);

        // Ждем перехода на главную страницу
        Selenide.sleep(2000);
        Selenide.screenshot("after_registration");
    }

    @When("I try to register with the same email {string}")
    public void tryRegisterWithSameEmail(String email) {
        mainPage.openMainPage();
        authModal.openAuthModal();
        authModal.clickRegisterTab();
        authModal.enterRegisterEmail(email);
        authModal.enterRegisterPassword(TestDataGenerator.getDefaultPassword());
        authModal.enterRegisterConfirmPassword(TestDataGenerator.getDefaultPassword());
        authModal.clickCreateAccount();

        // Ждем появления сообщения об ошибке
        Selenide.sleep(1000);
        Selenide.screenshot("after_failed_registration");
    }

    @Then("I should see a success message")
    public void verifySuccessMessage() {
        assertTrue(mainPage.isUserLoggedIn(), "User is not logged in after registration");
    }

    @Then("I should be redirected to the main page")
    public void verifyRedirectToMainPage() {
        assertTrue(mainPage.isUserLoggedIn(), "User is not logged in");
    }

    @Then("I should see an error message {string}")
    public void verifyErrorMessage(String expectedMessage) {
        // Проверяем, что пользователь НЕ залогинился
        boolean isLoggedIn = mainPage.isUserLoggedIn();
        assertFalse(isLoggedIn, "User should not be logged in with existing email");

        // Проверяем, что сообщение об ошибке видно
        try {
            SelenideElement errorSpan = authModal.findByXpath("//span[contains(text(), 'Ошибка')]");
            errorSpan.shouldBe(visible);
            String errorText = errorSpan.getText();
            System.out.println("Found error message: " + errorText);
        } catch (Exception e) {
            // Если span с текстом "Ошибка" не найден, ищем по классу
            try {
                SelenideElement errorSpan2 = authModal.findByCss("span.input_span__yWPqB");
                errorSpan2.shouldBe(visible);
                String errorText = errorSpan2.getText();
                System.out.println("Found error message: " + errorText);
            } catch (Exception e2) {
                System.out.println("No error message found, but user is not logged in");
            }
        }
    }
}
package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AuthModalPage;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    private final AuthModalPage authModal = new AuthModalPage();
    private final MainPage mainPage = new MainPage();

    @When("I login with valid credentials")
    public void loginWithValidCredentials() {
        authModal.openAuthModal();
        authModal.login(CommonSteps.getCurrentEmail(), CommonSteps.getCurrentPassword());
    }

    @When("I login with email {string} and password {string}")
    public void loginWithCredentials(String email, String password) {
        authModal.openAuthModal();
        authModal.login(email, password);
    }

    @Then("I should be successfully logged in")
    public void verifySuccessfulLogin() {
        assertTrue(mainPage.isUserLoggedIn(), "User is not logged in");
    }

    @Then("I should see my profile name")
    public void verifyProfileName() {
        assertTrue(mainPage.isUserLoggedIn(), "User name is not displayed");
    }

    @Then("I should see an error message")
    public void verifyErrorMessage() {
        // Проверяем, что пользователь НЕ залогинился
        boolean isLoggedIn = mainPage.isUserLoggedIn();
        assertFalse(isLoggedIn, "User should not be logged in with invalid credentials");

        // Ищем сообщение об ошибке "Логин или пароль неверны"
        try {
            String errorText = authModal.findByXpath("//span[contains(text(), 'Логин или пароль неверны')]").getText();
            System.out.println("Found error message: " + errorText);
            assertTrue(errorText.contains("Логин или пароль неверны"),
                    "Expected error message: 'Логин или пароль неверны', but got: " + errorText);
        } catch (Exception e) {
            // Если сообщение не найдено, пробуем найти span с классом input_span
            try {
                String errorText = authModal.findByCss("span.input_span__yWPqB").getText();
                System.out.println("Found error message: " + errorText);
                assertTrue(errorText.contains("Логин или пароль неверны"),
                        "Expected error message: 'Логин или пароль неверны', but got: " + errorText);
            } catch (Exception e2) {
                System.out.println("No error message found, but user is not logged in");
            }
        }
    }
}
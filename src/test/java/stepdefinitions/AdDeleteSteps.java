package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AdDeletePage;
import pages.AdCreationPage;
import pages.MainPage;
import utils.TestDataGenerator;

import static com.codeborne.selenide.Selenide.sleep;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Шаги удаления
public class AdDeleteSteps {

    private final MainPage mainPage = new MainPage();
    private final AdCreationPage adCreationPage = new AdCreationPage();
    private final AdDeletePage adDeletePage = new AdDeletePage();

    private String adTitle;
    private String adDescription;
    private String adPrice;

    @Given("I have created an ad")
    public void createAd() {
        adTitle = TestDataGenerator.generateUniqueAdTitle();
        adDescription = "Original description";
        adPrice = "100";

        System.out.println("=== CREATING AD ===");
        System.out.println("Title: " + adTitle);

        mainPage.clickCreateAd();
        sleep(1000);

        adCreationPage.enterTitle(adTitle);
        adCreationPage.enterDescription(adDescription);
        adCreationPage.enterPrice(adPrice);
        adCreationPage.clickPublish();
        System.out.println("Publish button clicked");

        sleep(3000);

        mainPage.openMainPage();
        sleep(1000);

        boolean exists = mainPage.isAdWithTitleExists(adTitle);
        System.out.println("Ad found: " + exists);
        assertTrue(exists, "Ad was not created");

        // Переходим на страницу объявления
        System.out.println("Navigating to ad page...");
        mainPage.clickAdByTitle(adTitle);
        sleep(1000);
    }

    @When("I click the delete button")
    public void clickDeleteButton() {
        System.out.println("Clicking delete button...");
        adDeletePage.clickDelete();
        sleep(500);
    }

    @Then("The ad should be removed from the list")
    public void verifyAdRemoved() {
        mainPage.openMainPage();
        sleep(1000);

        boolean exists = mainPage.isAdWithTitleExists(adTitle);
        System.out.println("Checking if ad exists: " + adTitle + " - Exists: " + exists);
        assertFalse(exists, "Ad with title '" + adTitle + "' still exists");
    }

    @Then("I should not see the ad anymore")
    public void verifyAdNotVisible() {
        sleep(1000);
        assertFalse(mainPage.isAdWithTitleExists(adTitle),
                "Ad still visible in the list");
    }
}
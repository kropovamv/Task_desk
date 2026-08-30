package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AdCreationPage;
import pages.AdEditPage;
import pages.MainPage;
import utils.TestDataGenerator;

import static com.codeborne.selenide.Selenide.sleep;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Редактирование
public class AdEditSteps {

    private final MainPage mainPage = new MainPage();
    private final AdCreationPage adCreationPage = new AdCreationPage();
    private final AdEditPage adEditPage = new AdEditPage();

    private String adTitle;
    private String adDescription;
    private String adPrice;

    @Given("I have created an ad with title {string}")
    public void createAd(String title) {
        adTitle = title;
        adDescription = "Original description";
        adPrice = "100";

        System.out.println("=== CREATING AD ===");
        System.out.println("Title: " + adTitle);

        mainPage.clickCreateAd();
        sleep(500);

        adCreationPage.enterTitle(adTitle);
        adCreationPage.enterDescription(adDescription);
        adCreationPage.enterPrice(adPrice);
        adCreationPage.clickPublish();

        sleep(2000);

        boolean exists = mainPage.isAdWithTitleExists(adTitle);
        System.out.println("Ad exists after creation: " + exists);
        assertTrue(exists, "Ad was not created");
    }

    @Given("I am viewing my ad")
    public void viewMyAd() {
        mainPage.clickAdByTitle(adTitle);
        sleep(500);
    }

    @When("I click the edit icon")
    public void clickEditIcon() {
        adEditPage.clickEditIcon();
    }

    @When("I change the ad title to {string}")
    public void changeAdTitle(String newTitle) {
        adTitle = newTitle;
        adEditPage.enterTitle(newTitle);
    }

    @When("I change the ad description to {string}")
    public void changeAdDescription(String description) {
        adDescription = description;
        adEditPage.enterDescription(description);
    }

    @When("I change the ad price to {string}")
    public void changeAdPrice(String price) {
        adPrice = price;
        adEditPage.enterPrice(price);
    }

    @When("I save the changes")
    public void saveChanges() {
        adEditPage.clickSave();
        sleep(1000);
    }

    @Then("The ad should be updated with the new title")
    public void verifyAdUpdatedWithNewTitle() {
        sleep(1000);
        boolean found = mainPage.isAdWithTitleExists(adTitle);
        System.out.println("Looking for ad with title: " + adTitle + " - Found: " + found);
        assertTrue(found, "Ad with updated title '" + adTitle + "' was not found");
    }

    @Then("The ad should display the updated information")
    public void verifyAdUpdatedInfo() {
        sleep(1000);
        assertTrue(mainPage.isAdWithTitleExists(adTitle),
                "Ad with title '" + adTitle + "' was not found");
    }
}
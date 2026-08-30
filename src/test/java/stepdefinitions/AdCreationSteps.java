package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AdCreationPage;
import pages.MainPage;
import utils.TestDataGenerator;

import static org.junit.jupiter.api.Assertions.assertTrue;

// Шаги создания
public class AdCreationSteps {

    private final MainPage mainPage = new MainPage();
    private final AdCreationPage adCreationPage = new AdCreationPage();

    private String adTitle;
    private String adDescription;
    private String adPrice;

    @Given("I am on the create ad page")
    public void openCreateAdPage() {
        mainPage.clickCreateAd();
    }

    @When("I fill in ad details with valid data")
    public void fillAdDetails() {
        adTitle = TestDataGenerator.generateUniqueAdTitle();
        adDescription = TestDataGenerator.generateUniqueAdDescription();
        adPrice = TestDataGenerator.generatePrice();

        adCreationPage.enterTitle(adTitle);
        adCreationPage.enterDescription(adDescription);
        adCreationPage.enterPrice(adPrice);
    }

    @When("I submit the ad")
    public void submitAd() {
        adCreationPage.clickPublish();
    }

    @When("I create an ad with title {string} and description {string}")
    public void createAdWithData(String title, String description) {
        adTitle = title;
        adDescription = description;
        adPrice = TestDataGenerator.generatePrice();

        adCreationPage.createAd(
                title,
                description,
                adPrice
        );
    }

    @Then("The ad should be successfully created")
    public void verifyAdCreated() {
        assertTrue(mainPage.isAdWithTitleExists(adTitle),
                "Ad with title '" + adTitle + "' was not found");
    }

    @Then("I should see the ad in the list")
    public void verifyAdInList() {
        assertTrue(mainPage.isAdWithTitleExists(adTitle),
                "Ad with title '" + adTitle + "' was not found in the list");
    }
}
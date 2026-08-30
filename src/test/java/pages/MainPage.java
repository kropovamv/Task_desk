package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

public class MainPage extends BasePage {

    private final SelenideElement createAdButton = findByXpath("//button[contains(text(), 'Разместить объявление')]");
    private final SelenideElement userName = findByCss("h3.profileText.name");
    private final SelenideElement logoutButton = findByCss("button.btnSmall");
    private final SelenideElement userAvatar = findByCss("svg.svgSmall");

    private final SelenideElement userNameAlt1 = findByXpath("//h3[contains(@class, 'profileText')]");
    private final SelenideElement userNameAlt2 = findByXpath("//h3[contains(@class, 'name')]");

    private final ElementsCollection adImages = $$("img.picture");
    private final ElementsCollection adTitles = $$("h2.h2");

    private static final String BASE_URL = "https://qa-desk.education-services.ru";

    public void clickCreateAd() {
        createAdButton.click();
    }

    public boolean isUserLoggedIn() {
        try {
            if (userName.isDisplayed()) {
                System.out.println("Found user name via h3.profileText.name: " + userName.getText());
                return true;
            }
            if (userNameAlt1.isDisplayed()) {
                System.out.println("Found user name via alt1: " + userNameAlt1.getText());
                return true;
            }
            if (userNameAlt2.isDisplayed()) {
                System.out.println("Found user name via alt2: " + userNameAlt2.getText());
                return true;
            }
            return false;
        } catch (Exception e) {
            System.out.println("Error checking user login: " + e.getMessage());
            return false;
        }
    }

    public String getUserName() {
        try {
            if (userName.isDisplayed()) {
                return userName.getText();
            }
            if (userNameAlt1.isDisplayed()) {
                return userNameAlt1.getText();
            }
            if (userNameAlt2.isDisplayed()) {
                return userNameAlt2.getText();
            }
            return "";
        } catch (Exception e) {
            return "";
        }
    }

    public void openMainPage() {
        open(BASE_URL);
        sleep(1000);
    }

    public void logout() {
        logoutButton.click();
    }

    public void clickUserAvatar() {
        userAvatar.click();
    }

    public ElementsCollection getAdTitles() {
        return adTitles;
    }

    public String getFirstAdTitle() {
        if (adTitles.size() > 0) {
            return adTitles.get(0).getText();
        }
        return "";
    }

    public String getFirstAdPrice() {
        if (adTitles.size() > 1) {
            return adTitles.get(1).getText();
        }
        return "";
    }

    public void clickFirstAd() {
        if (adImages.size() > 0) {
            adImages.get(0).click();
        }
    }

    public void refreshPage() {
        com.codeborne.selenide.Selenide.refresh();
        sleep(1000);
    }

    public boolean isAdWithTitleExists(String title) {
        try {
            sleep(1000);

            int pageNumber = 1;

            while (true) {
                System.out.println("=== SEARCHING FOR AD - PAGE " + pageNumber + " ===");
                System.out.println("Looking for title: '" + title + "'");
                System.out.println("Total ads on this page: " + adTitles.size());

                for (SelenideElement element : adTitles) {
                    String text = element.getText();
                    System.out.println("Found: '" + text + "'");
                    if (text.equals(title)) {
                        System.out.println("✅ AD FOUND on page " + pageNumber + "!");
                        return true;
                    }
                }

                // Ищем кнопку ">" (следующая страница) (листаем)
                SelenideElement nextButton = null;
                try {
                    // Ищем кнопку с текстом ">"
                    nextButton = findByXpath("//button[contains(text(), '>')]");
                    if (nextButton != null && nextButton.isDisplayed() && nextButton.isEnabled()) {
                        System.out.println("Going to next page...");
                        nextButton.click();
                        sleep(1000);
                        pageNumber++;
                        continue;
                    }
                } catch (Exception e) {
                    System.out.println("Next button with '>' not found");
                }

                // Если не нашли по тексту, ищем по классу пагинации
                try {
                    nextButton = findByXpath("//button[contains(@class, 'pagination')] | //*[contains(@class, 'pagination')]//button");
                    if (nextButton != null && nextButton.isDisplayed() && nextButton.isEnabled()) {
                        String buttonText = nextButton.getText();
                        if (buttonText.contains(">") || buttonText.contains("Следующая") || buttonText.contains("Next")) {
                            System.out.println("Going to next page...");
                            nextButton.click();
                            sleep(1000);
                            pageNumber++;
                            continue;
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Pagination button not found");
                }

                System.out.println("No more pages");
                break;
            }

            System.out.println("❌ AD NOT FOUND on any page!");
            return false;
        } catch (Exception e) {
            System.out.println("Error checking ad existence: " + e.getMessage());
            return false;
        }
    }

    public void clickAdByTitle(String title) {
        for (SelenideElement element : adTitles) {
            if (element.getText().equals(title)) {
                element.click();
                return;
            }
        }
    }

    public SelenideElement getCreateAdButton() {
        return createAdButton;
    }

    public SelenideElement getUserNameElement() {
        return userName;
    }
}
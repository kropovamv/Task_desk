package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.sleep;

public class AdCreationPage extends BasePage {

    // === ЛОКАТОРЫ страницы===
    private final SelenideElement titleInput = findByCss("input[name='name']");
    private final SelenideElement descriptionTextarea = findByCss("textarea[name='description']");
    private final SelenideElement priceInput = findByCss("input[name='price']");
    private final SelenideElement publishButton = findByXpath("//button[contains(text(), 'Опубликовать')]");

    // === МЕТОДЫ ===
    public void enterTitle(String title) {
        titleInput.val(title);
    }

    public void enterDescription(String description) {
        descriptionTextarea.val(description);
    }

    public void enterPrice(String price) {
        priceInput.val(price);
    }

    public void clickPublish() {
        publishButton.click();
        sleep(1000);
    }

    public void createAd(String title, String description, String price) {
        enterTitle(title);
        enterDescription(description);
        enterPrice(price);
        clickPublish();
    }
}
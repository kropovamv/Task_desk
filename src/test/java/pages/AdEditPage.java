package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.sleep;

public class AdEditPage extends BasePage {

    // === ЛОКАТОРЫ ===
    // Локаторы для кнопки редактирования, сохранения
    private final SelenideElement editButton = findByXpath("//button[contains(text(), 'Редактировать объявление')]");

    private final SelenideElement titleInput = findByCss("input[name='name']");
    private final SelenideElement descriptionTextarea = findByCss("textarea[name='description']");
    private final SelenideElement priceInput = findByCss("input[name='price']");
    private final SelenideElement saveButton = findByXpath("//button[contains(text(), 'Сохранить изменения')]");

    // === МЕТОДЫ ===
    public void clickEditIcon() {
        editButton.shouldBe(visible);
        sleep(500);
        editButton.click();
        sleep(500);
    }

    public void enterTitle(String title) {
        titleInput.shouldBe(visible);
        titleInput.click();
        titleInput.clear();
        titleInput.val(title);
    }

    public void enterDescription(String description) {
        descriptionTextarea.shouldBe(visible);
        descriptionTextarea.click();
        descriptionTextarea.clear();
        descriptionTextarea.val(description);
    }

    public void enterPrice(String price) {
        priceInput.shouldBe(visible);
        priceInput.click();
        priceInput.clear();
        priceInput.val(price);
    }

    public void clickSave() {
        saveButton.shouldBe(visible);
        saveButton.click();
        sleep(2000);
    }
}
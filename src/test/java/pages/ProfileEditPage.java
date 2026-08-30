package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;

public class ProfileEditPage extends BasePage {

    // Локаторы для страницы для редактирования профиля
    private final SelenideElement nameInput = findByCss("input[name='name']");
    private final SelenideElement saveButton = findByXpath("//button[contains(text(), 'Сохранить')]");
    private final SelenideElement avatarIcon = findByCss("svg.svgSmall");

    public void clickAvatar() {
        avatarIcon.click();
    }

    public void enterName(String name) {
        nameInput.val(name);
    }

    public String getNameValue() {
        return nameInput.getValue();
    }

    public void clickSave() {
        saveButton.click();
    }

    public void updateName(String newName) {
        clickAvatar();
        nameInput.shouldBe(visible);
        enterName(newName);
        clickSave();
    }
}
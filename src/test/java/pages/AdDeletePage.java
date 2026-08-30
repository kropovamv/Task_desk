package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.sleep;

public class AdDeletePage extends BasePage {

    // Кнопка "Удалить" на странице объявления сайта
    private final SelenideElement deleteButton = findByXpath("//button[contains(text(), 'Удалить')]");

    public void clickDelete() {
        deleteButton.shouldBe(visible);
        sleep(500);
        deleteButton.click();
        sleep(500);
        System.out.println("Delete button clicked");
    }
}
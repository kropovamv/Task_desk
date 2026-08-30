package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public abstract class BasePage {

    private static final String BASE_URL = "https://qa-desk.education-services.ru";

    // Открыть главную страницу сайта
    public void openMainPage() {
        open(BASE_URL);
    }

    // Открыть страницу регистрации напрямую
    public void openRegistrationPage() {
        open(BASE_URL + "/register");
    }

    public SelenideElement findByXpath(String xpath) {
        return $(By.xpath(xpath));
    }

    public SelenideElement findByCss(String css) {
        return $(By.cssSelector(css));
    }

    public SelenideElement findById(String id) {
        return $(By.id(id));
    }
}
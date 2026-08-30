package hooks;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import static com.codeborne.selenide.Selenide.open;

public class Hooks {

    @Before
    public void setUp() {
        Configuration.browser = "firefox"; // браузер
        Configuration.headless = false;
        Configuration.timeout = 10000;
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = false;
        Configuration.reportsFolder = "target/selenide-screenshots";

        open("https://qa-desk.education-services.ru");
        Selenide.clearBrowserCookies();
        Selenide.clearBrowserLocalStorage();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            Selenide.screenshot(scenario.getName().replace(" ", "_"));
        }

        Selenide.closeWebDriver();
    }
}
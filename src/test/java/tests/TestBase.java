package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import config.MobileConfig;
import drivers.BrowserStackDriver;
import helpers.Attach;
import io.qameta.allure.selenide.AllureSelenide;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.logevents.SelenideLogger.addListener;

public class TestBase {

    protected static MobileConfig config;

    @BeforeAll
    public static void setUp() {
        config = ConfigFactory.create(MobileConfig.class, System.getProperties());

        addListener("AllureSelenide", new AllureSelenide());

        Configuration.browser = BrowserStackDriver.class.getName();
        Configuration.browserSize = null;
        Configuration.timeout = config.testTimeout();
    }

    @BeforeEach
    public void beforeEach() {
        open();
    }

    @AfterEach
    public void afterEach() {
        String sessionId = Attach.getSessionId();

        Attach.screenshot();
        Attach.pageSource();

        if (sessionId != null) {
            Attach.addVideo(sessionId);
        }

        closeWebDriver();
    }
}
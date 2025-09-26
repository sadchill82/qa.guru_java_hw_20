package pages.ios;

import com.codeborne.selenide.SelenideElement;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class IOSArticlePage {

    private final SelenideElement articleTitle = $(AppiumBy.className("XCUIElementTypeNavigationBar"));
    private final SelenideElement articleContent = $(AppiumBy.className("XCUIElementTypeWebView"));

    @Step("Verify article is loaded")
    public IOSArticlePage verifyArticleLoaded() {
        articleTitle.shouldBe(visible);
        articleContent.shouldBe(visible);
        return this;
    }

    @Step("Get article title")
    public String getArticleTitle() {
        return articleTitle.shouldBe(visible).getText();
    }

    @Step("Verify article contains text: {text}")
    public IOSArticlePage verifyArticleContainsText(String text) {
        articleContent.shouldHave(text(text));
        return this;
    }
}
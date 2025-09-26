package pages.android;

import com.codeborne.selenide.SelenideElement;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class ArticlePage {

    private final SelenideElement articleTitle = $(AppiumBy.className("android.widget.TextView"));
    private final SelenideElement articleContent = $(AppiumBy.id("org.wikipedia:id/view_wiki_article_container"));

    @Step("Verify article is loaded")
    public ArticlePage verifyArticleLoaded() {
        articleTitle.shouldBe(visible);
        articleContent.shouldBe(visible);
        return this;
    }

    @Step("Get article title")
    public String getArticleTitle() {
        return articleTitle.shouldBe(visible).getText();
    }

    @Step("Verify article contains text: {text}")
    public ArticlePage verifyArticleContainsText(String text) {
        articleContent.shouldHave(text(text));
        return this;
    }
}
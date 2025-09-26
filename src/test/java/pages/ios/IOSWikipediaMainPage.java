package pages.ios;

import com.codeborne.selenide.SelenideElement;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class IOSWikipediaMainPage {

    private final SelenideElement searchField = $(AppiumBy.accessibilityId("Search"));
    private final SelenideElement searchInput = $(AppiumBy.className("XCUIElementTypeSearchField"));

    @Step("Open search")
    public IOSWikipediaMainPage openSearch() {
        searchField.shouldBe(visible).click();
        return this;
    }

    @Step("Enter search query: {query}")
    public IOSWikipediaMainPage enterSearchQuery(String query) {
        searchInput.shouldBe(visible).setValue(query);
        return this;
    }

    @Step("Verify search results are displayed")
    public IOSWikipediaMainPage verifySearchResults() {
        $(AppiumBy.className("XCUIElementTypeTable")).shouldBe(visible);
        return this;
    }

    @Step("Open first search result")
    public IOSArticlePage openFirstResult() {
        $(AppiumBy.className("XCUIElementTypeCell")).shouldBe(visible).click();
        return new IOSArticlePage();
    }
}
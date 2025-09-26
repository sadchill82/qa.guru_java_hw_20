package pages.android;

import com.codeborne.selenide.SelenideElement;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class WikipediaMainPage {

    private final SelenideElement searchField = $(AppiumBy.accessibilityId("Search Wikipedia"));
    private final SelenideElement searchInput = $(AppiumBy.id("org.wikipedia:id/search_src_text"));

    @Step("Open search")
    public WikipediaMainPage openSearch() {
        searchField.shouldBe(visible).click();
        return this;
    }

    @Step("Enter search query: {query}")
    public WikipediaMainPage enterSearchQuery(String query) {
        searchInput.shouldBe(visible).setValue(query);
        return this;
    }

    @Step("Verify search results are displayed")
    public WikipediaMainPage verifySearchResults() {
        $(AppiumBy.id("org.wikipedia:id/search_results_list")).shouldBe(visible);
        return this;
    }

    @Step("Open first search result")
    public ArticlePage openFirstResult() {
        $(AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView//android.view.ViewGroup[1]"))
                .shouldBe(visible).click();
        return new ArticlePage();
    }
}
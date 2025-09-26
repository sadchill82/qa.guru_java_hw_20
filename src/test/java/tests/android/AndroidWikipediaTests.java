package tests.android;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.android.ArticlePage;
import pages.android.WikipediaMainPage;
import tests.TestBase;

import static org.junit.jupiter.api.Assertions.*;

@Tag("android")
@Tag("smoke")
@Epic("Mobile Wikipedia Tests")
@Feature("Android Wikipedia App")
public class AndroidWikipediaTests extends TestBase {

    @Test
    @Story("Search functionality")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Search for articles on Android")
    public void searchTest() {
        new WikipediaMainPage()
                .openSearch()
                .enterSearchQuery("Java programming")
                .verifySearchResults();
    }

    @Test
    @Story("Article opening")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Open and verify article content on Android")
    public void openArticleTest() {
        String searchTerm = "Selenium WebDriver";

        ArticlePage articlePage = new WikipediaMainPage()
                .openSearch()
                .enterSearchQuery(searchTerm)
                .openFirstResult();

        articlePage.verifyArticleLoaded();

        String title = articlePage.getArticleTitle();
        assertFalse(title.isEmpty(), "Article title should not be empty");
    }

    @Test
    @Tag("regression")
    @Story("Search functionality")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Search for programming languages on Android")
    public void searchProgrammingLanguageTest() {
        new WikipediaMainPage()
                .openSearch()
                .enterSearchQuery("Python programming language")
                .verifySearchResults();
    }

    @Test
    @Story("Article content verification")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Verify article content on Android")
    public void verifyArticleContentTest() {
        String searchTerm = "Mobile application development";

        ArticlePage articlePage = new WikipediaMainPage()
                .openSearch()
                .enterSearchQuery(searchTerm)
                .openFirstResult();

        articlePage.verifyArticleLoaded();

        // Verify article content is not empty
        String title = articlePage.getArticleTitle();
        assertNotNull(title, "Article title should not be null");
        assertTrue(title.length() > 0, "Article title should contain text");
    }
}
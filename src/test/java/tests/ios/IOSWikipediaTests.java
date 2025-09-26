package tests.ios;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.ios.IOSArticlePage;
import pages.ios.IOSWikipediaMainPage;
import tests.TestBase;

import static org.junit.jupiter.api.Assertions.*;

@Tag("ios")
@Tag("smoke")
@Epic("Mobile Wikipedia Tests")
@Feature("iOS Wikipedia App")
public class IOSWikipediaTests extends TestBase {

    @Test
    @Story("Search functionality")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Search for articles on iOS")
    public void searchTest() {
        new IOSWikipediaMainPage()
                .openSearch()
                .enterSearchQuery("Swift programming")
                .verifySearchResults();
    }

    @Test
    @Story("Article opening")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Open and verify article content on iOS")
    public void openArticleTest() {
        String searchTerm = "iOS development";

        IOSArticlePage articlePage = new IOSWikipediaMainPage()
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
    @DisplayName("Search for mobile development on iOS")
    public void searchMobileDevelopmentTest() {
        new IOSWikipediaMainPage()
                .openSearch()
                .enterSearchQuery("Mobile app development")
                .verifySearchResults();
    }

    @Test
    @Story("Article content verification")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Verify article content on iOS")
    public void verifyArticleContentTest() {
        String searchTerm = "Artificial Intelligence";

        IOSArticlePage articlePage = new IOSWikipediaMainPage()
                .openSearch()
                .enterSearchQuery(searchTerm)
                .openFirstResult();

        articlePage.verifyArticleLoaded();

        String title = articlePage.getArticleTitle();
        assertNotNull(title, "Article title should not be null");
        assertTrue(title.length() > 0, "Article title should contain text");
    }
}
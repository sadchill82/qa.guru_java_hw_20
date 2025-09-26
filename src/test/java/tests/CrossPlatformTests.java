package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.android.WikipediaMainPage;
import pages.ios.IOSWikipediaMainPage;

@Tag("crossplatform")
@Tag("regression")
@Epic("Cross-Platform Mobile Tests")
@Feature("Search Functionality")
public class CrossPlatformTests extends TestBase {

    @ParameterizedTest
    @ValueSource(strings = {"Java", "Python", "JavaScript", "Mobile development", "Artificial Intelligence"})
    @Story("Parameterized search tests")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Search for various topics across platforms")
    public void parameterizedSearchTest(String searchQuery) {
        if ("android".equalsIgnoreCase(config.platformName())) {
            new WikipediaMainPage()
                    .openSearch()
                    .enterSearchQuery(searchQuery)
                    .verifySearchResults();
        } else {
            new IOSWikipediaMainPage()
                    .openSearch()
                    .enterSearchQuery(searchQuery)
                    .verifySearchResults();
        }
    }
}
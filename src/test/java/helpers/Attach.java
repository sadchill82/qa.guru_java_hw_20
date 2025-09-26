package helpers;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.nio.charset.StandardCharsets;

import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class Attach {

    @Attachment(value = "Screenshot", type = "image/png")
    public static byte[] screenshot() {
        return ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.BYTES);
    }

    @Attachment(value = "Page source", type = "text/html")
    public static byte[] pageSource() {
        return getWebDriver().getPageSource().getBytes(StandardCharsets.UTF_8);
    }

    @Attachment(value = "Video", type = "text/html", fileExtension = ".html")
    public static String addVideo(String sessionId) {
        return "<html><body><video width='100%' height='100%' controls autoplay><source src='"
                + getBrowserstackVideoUrl(sessionId) + "' type='video/mp4'></video></body></html>";
    }

    public static String getBrowserstackVideoUrl(String sessionId) {
        return "https://api.browserstack.com/app-automate/sessions/" + sessionId + ".mp4";
    }

    public static String getSessionId() {
        try {
            return ((RemoteWebDriver) getWebDriver()).getSessionId().toString();
        } catch (Exception e) {
            return null;
        }
    }
}
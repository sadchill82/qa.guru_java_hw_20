package drivers;

import com.codeborne.selenide.WebDriverProvider;
import config.MobileConfig;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import javax.annotation.Nonnull;
import java.net.MalformedURLException;
import java.net.URL;

public class BrowserStackDriver implements WebDriverProvider {

    private static final MobileConfig config = ConfigFactory.create(MobileConfig.class, System.getProperties());

    @Nonnull
    @Override
    public WebDriver createDriver(@Nonnull Capabilities capabilities) {
        validateConfig();

        try {
            URL url = new URL(config.browserstackUrl());
            String platformName = config.platformName().toLowerCase();

            System.out.println("Creating driver for platform: " + platformName);
            System.out.println("Device: " + config.deviceName());
            System.out.println("OS Version: " + config.platformVersion());
            System.out.println("App ID: " + config.browserstackApp());

            return switch (platformName) {
                case "android" -> createAndroidDriver(url);
                case "ios" -> createIOSDriver(url);
                default -> throw new IllegalArgumentException("Unsupported platform: " + platformName);
            };
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid BrowserStack URL: " + config.browserstackUrl(), e);
        } catch (Exception e) {
            System.err.println("Failed to create WebDriver: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("WebDriver creation failed", e);
        }
    }

    private void validateConfig() {
        System.out.println("=== BrowserStack Configuration Validation ===");
        System.out.println("BrowserStack URL: " + config.browserstackUrl());
        System.out.println("Username: " + (config.browserstackUsername() != null && !config.browserstackUsername().isEmpty() ? "SET (length: " + config.browserstackUsername().length() + ")" : "NOT SET"));
        System.out.println("Access Key: " + (config.browserstackAccessKey() != null && !config.browserstackAccessKey().isEmpty() ? "SET (length: " + config.browserstackAccessKey().length() + ")" : "NOT SET"));
        System.out.println("App ID: " + config.browserstackApp());
        System.out.println("Device Name: " + config.deviceName());
        System.out.println("Platform: " + config.platformName());
        System.out.println("OS Version: " + config.platformVersion());
        System.out.println("===============================================");

        if (config.browserstackUsername() == null || config.browserstackUsername().isEmpty()) {
            throw new IllegalArgumentException("BrowserStack username is not set");
        }
        if (config.browserstackAccessKey() == null || config.browserstackAccessKey().isEmpty()) {
            throw new IllegalArgumentException("BrowserStack access key is not set");
        }
        if (config.browserstackApp() == null || config.browserstackApp().isEmpty()) {
            throw new IllegalArgumentException("BrowserStack app ID is not set");
        }
        if (config.deviceName() == null || config.deviceName().isEmpty()) {
            throw new IllegalArgumentException("Device name is not set");
        }
        if (config.platformVersion() == null || config.platformVersion().isEmpty()) {
            throw new IllegalArgumentException("Platform version is not set");
        }
    }

    private AndroidDriver createAndroidDriver(URL url) {
        DesiredCapabilities caps = new DesiredCapabilities();

        // BrowserStack credentials
        caps.setCapability("browserstack.user", config.browserstackUsername());
        caps.setCapability("browserstack.key", config.browserstackAccessKey());

        // Device configuration
        caps.setCapability("deviceName", config.deviceName());
        caps.setCapability("osVersion", config.platformVersion());
        caps.setCapability("platformName", "Android");

        // App configuration
        caps.setCapability("app", config.browserstackApp());

        // BrowserStack specific capabilities
        caps.setCapability("project", "Mobile Test Automation");
        caps.setCapability("build", "Build " + System.getProperty("buildNumber", "local-" + System.currentTimeMillis()));
        caps.setCapability("name", "Android Test " + Thread.currentThread().getId());
        caps.setCapability("browserstack.debug", true);
        caps.setCapability("browserstack.networkProfile", "4g-lte-advanced-good");
        caps.setCapability("browserstack.console", "info");
        caps.setCapability("browserstack.networkLogs", true);

        // Appium specific capabilities
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("newCommandTimeout", 300);
        caps.setCapability("autoGrantPermissions", true);
        caps.setCapability("noReset", false);
        caps.setCapability("fullReset", false);

        return new AndroidDriver(url, caps);
    }

    private IOSDriver createIOSDriver(URL url) {
        DesiredCapabilities caps = new DesiredCapabilities();

        // BrowserStack credentials
        caps.setCapability("browserstack.user", config.browserstackUsername());
        caps.setCapability("browserstack.key", config.browserstackAccessKey());

        // Device configuration
        caps.setCapability("deviceName", config.deviceName());
        caps.setCapability("osVersion", config.platformVersion());
        caps.setCapability("platformName", "iOS");

        // App configuration
        caps.setCapability("app", config.browserstackApp());

        // BrowserStack specific capabilities
        caps.setCapability("project", "Mobile Test Automation");
        caps.setCapability("build", "Build " + System.getProperty("buildNumber", "local-" + System.currentTimeMillis()));
        caps.setCapability("name", "iOS Test " + Thread.currentThread().getId());
        caps.setCapability("browserstack.debug", true);
        caps.setCapability("browserstack.networkProfile", "4g-lte-advanced-good");
        caps.setCapability("browserstack.console", "info");
        caps.setCapability("browserstack.networkLogs", true);

        // Appium specific capabilities
        caps.setCapability("automationName", "XCUITest");
        caps.setCapability("newCommandTimeout", 300);
        caps.setCapability("autoAcceptAlerts", true);
        caps.setCapability("noReset", false);
        caps.setCapability("fullReset", false);

        return new IOSDriver(url, caps);
    }
}
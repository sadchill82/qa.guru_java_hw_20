package config;

import org.aeonbits.owner.Config;

@Config.Sources({
        "system:properties",
        "classpath:config/browserstack.properties",
        "classpath:config/${platform}.properties"
})
public interface MobileConfig extends Config {

    @Key("browserstackUsername")
    String browserstackUsername();

    @Key("browserstackAccesskey")
    String browserstackAccessKey();

    @Key("browserstackUrl")
    String browserstackUrl();

    @Key("browserstackApp")
    @DefaultValue("bs://sample.app")
    String browserstackApp();

    @Key("deviceName")
    @DefaultValue("Google Pixel 7")
    String deviceName();

    @Key("platformName")
    @DefaultValue("android")
    String platformName();

    @Key("platformVersion")
    @DefaultValue("13.0")
    String platformVersion();

    @Key("testTimeout")
    @DefaultValue("30000")
    long testTimeout();

    @Key("browserstackDebug")
    @DefaultValue("true")
    boolean browserstackDebug();

    @Key("browserstackNetworkProfile")
    @DefaultValue("4g-lte-advanced-good")
    String browserstackNetworkProfile();
}
package com.quantumheal.driver;


import com.quantumheal.config.Config;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DriverFactory {

    @Autowired
    private Config config;

    static WebDriver rawDriver;

    public WebDriver createDriver() {
        if ("chrome".equalsIgnoreCase(config.browser())) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            if (config.headless()) options.addArguments("--headless=new");
            rawDriver = new ChromeDriver(options);
        } else {
            throw new IllegalArgumentException("Browser not supported");
        }

        // TODO Wrap with Healium for self-healing
        return rawDriver;
    }

    public static WebDriver getDriver() {
        return rawDriver;
    }
}
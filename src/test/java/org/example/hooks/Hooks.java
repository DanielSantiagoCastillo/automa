package org.example.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.serenitybdd.core.Serenity;
import org.openqa.selenium.WebDriver;

public class Hooks {

    private static WebDriver driver;

    @Before
    public void setUp() {
        // Serenity crea y registra el driver según serenity.conf
        driver = Serenity.getDriver();
        driver.manage().window().maximize();
    }

    public static WebDriver getDriver() {
        // Todos tus PageObjects pueden seguir usando esto
        return Serenity.getDriver();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}


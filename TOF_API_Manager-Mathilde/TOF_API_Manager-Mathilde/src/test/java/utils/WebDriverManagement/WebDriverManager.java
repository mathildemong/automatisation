package utils.WebDriverManagement;


import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class WebDriverManager {

    private static WebDriver driver;

    /**
     * Initialize WebDriver based on the specified browser type.
     *
     * @param browserName The browser type (e.g., "chrome", "firefox", "edge").
     */
    public static void initializeDriver(String browserName) {
        if (driver == null) {
            switch (browserName.toLowerCase()) {
                case "chrome":
                    System.out.println("Lancement de Chrome...");
                    ChromeOptions chromeOptions = new ChromeOptions();
                    driver = new ChromeDriver(chromeOptions);
                    break;

                case "firefox":
                    System.out.println("Lancement de Firefox...");
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    driver = new FirefoxDriver(firefoxOptions);
                    break;

                case "edge":
                    System.out.println("Lancement de Edge...");
                    EdgeOptions edgeOptions = new EdgeOptions();
                    driver = new EdgeDriver(edgeOptions);
                    break;

                default:
                    throw new IllegalArgumentException("Driver not defined: " + browserName);
            }

            // Configure default settings for the driver
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
        }
    }

    /**
     * Get the current WebDriver instance.
     *
     * @return The WebDriver instance.
     */
    public static WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("WebDriver has not been initialized. Call initializeDriver() first.");
        }
        return driver;
    }

    /**
     * Quit and clean up the WebDriver instance.
     */
    public static void quitDriver(Scenario scenario) {
        if (scenario.isFailed() & !(driver == null)) {
            driver.quit();
            System.out.println("Le scenario a échoué donc je quitte le navigateur.");
        } else if (!scenario.isFailed() & !(driver == null)) {
            driver.quit();
            System.out.println("Le scenario est terminé sans échec et je quitte le navigateur");
        } else {
            System.out.println("Le scenario est terminé sans lancer de Webdriver");
        }
    }
}
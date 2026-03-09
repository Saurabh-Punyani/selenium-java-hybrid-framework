package driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;


public class DriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();


    public static void initDriver(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            driver.set(getChromeDriver());
        } else if (browser.equalsIgnoreCase("edge")) {
            driver.set(getEdgeDriver        ());
        }
        driver.get().manage().window().maximize();
    }

    private static WebDriver getChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        return new ChromeDriver(options);
    }

    private static WebDriver getEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        return new EdgeDriver(options);
    }

    public static WebDriver getDriver(){
        return driver.get();
    }

    public static void unload() {
        driver.remove();
    }
}

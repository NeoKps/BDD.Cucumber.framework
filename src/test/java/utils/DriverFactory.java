package utils;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    public static WebDriver driver;
    static Properties prop = ConfigReader.initProperties();
    static String browser = prop.getProperty("browser");

    public static WebDriver initDriver() {
        //driver = new ChromeDriver();
    	if (browser.equalsIgnoreCase("chrome")) {
    	    driver = new ChromeDriver();
    	}
    	else if (browser.equalsIgnoreCase("edge")) {
    	    driver = new EdgeDriver();
    	}
    	else if (browser.equalsIgnoreCase("firefox")) {
    	    driver = new FirefoxDriver();
    	}
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
        
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}

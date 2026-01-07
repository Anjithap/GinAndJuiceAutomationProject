package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import utils.ConfigReader;
import utils.DriverFactory;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ConfigReader.loadProperties();
        driver = DriverFactory.initDriver(ConfigReader.getProperty("browser"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(ConfigReader.getProperty("baseUrl"));
        System.out.println("Loaded URL: " + driver.getCurrentUrl());

    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    public WebDriver getDriver() {
        return driver;
    }
}

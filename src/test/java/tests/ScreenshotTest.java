package tests;//package pages;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotTest {
    WebDriver driver;
    String screenshotDir;

    @BeforeClass
    public void setup() {
        WebDriverManager.firefoxdriver().setup();
//        driver = new ChromeDriver();
        driver = new FirefoxDriver();
        driver.manage().window().maximize();

        // Define screenshot folder inside project
        String projectPath = System.getProperty("user.dir");
        screenshotDir = projectPath + File.separator + "screenshots";

        // Create folder if it doesn’t exist
        boolean mkdirs = new File(screenshotDir).mkdirs();
    }

    @Test
    public void captureScreenshotTest() throws IOException {
        driver.get("https://www.google.com");

        // Generate unique filename with timestamp
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotPath = screenshotDir + File.separator + "screenshot_" + timestamp + ".png";

        // Capture and save
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenshot, new File(screenshotPath));

        System.out.println("Screenshot saved at: " + screenshotPath);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

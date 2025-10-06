package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class Asserts {
    private WebDriver driver;

    @BeforeTest
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");
    }
    @Test()
    public void loginToOrangeHrm() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement usernameInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("username")));
        usernameInput.sendKeys("Admin");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        Thread.sleep(1000);
//        driver.findElement(By.xpath("//button[@type='submit']")).click();
//        Thread.sleep(2000);

//        String url = driver.getCurrentUrl();
//        url.contains("dashboard");
//        System.out.println(url);
//        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "URL does not contain 'dashboard'");
//        String expectedTitle = "OrangeHRM";
//        String actualTitle = driver.getTitle();
//        Assert.assertEquals(actualTitle, expectedTitle, "Page title does not match the expected title");
//        WebElement dashboardHeader = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
//        Assert.assertTrue(dashboardHeader.isDisplayed(), "Dashboard header is not displayed");
        Assert.assertNotEquals(driver.getCurrentUrl(),
                "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login",
                "Login failed, still on login page");
        // Meaning:
//This checks that the current URL is NOT the login page URL.
//
//If the URL is still the login page, the test fails with the message "Login failed, still on login page".
//
//If the URL changed (e.g., to the dashboard), the test passes.
//                Assert.assertNotEquals tries to assert that these two values (a boolean and a string) are not equal.
        Assert.assertFalse(driver.getCurrentUrl().contains("auth/login"),
                "Login failed, still on login page");


// isSelected() method checks if the element is selected.
//        isEnabled() method checks if the element is enabled.
    }

    @AfterTest
    public void tearDown() {
        // Close the browser
        if (driver != null) {
            driver.quit();
        }
    }
}

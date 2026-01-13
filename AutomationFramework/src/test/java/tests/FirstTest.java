package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstTest {
    WebDriver driver;
    @BeforeMethod
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.get("https://www.google.com/");
    }
    @Test
    public void VerifyGoogleTitle() {
        String title = driver.getTitle();
        Assert.assertEquals(title, "Google");
    }

    @Test
    public void VerifyGoogleUrl(){
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("google"));
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}

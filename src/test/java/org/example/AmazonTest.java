package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
public class AmazonTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.amazon.in");

        // driver.navigate().refresh();

        System.out.println("Browser Opened");

    }

    @Test
    public void searchLaptop() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("twotabsearchtextbox"))
        );

        searchBox.sendKeys("iphone");

        driver.findElement(By.id("nav-search-submit-button")).click();

        System.out.println(driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();

        System.out.println("Browser Closed");

    }
}
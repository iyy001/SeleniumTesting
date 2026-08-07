package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class Google {
    WebDriver driver;
    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
    }

    @Test
    public void GoogleSearch(){
        WebElement element=driver.findElement(By.name("q"));
        element.clear();
        element.sendKeys("Selenium Automations");
        element.submit();
    }
    @AfterMethod
    public void teardown(){
        driver.quit();
    }
}

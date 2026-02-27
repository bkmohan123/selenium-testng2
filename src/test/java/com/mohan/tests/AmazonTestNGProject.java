package com.mohan.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.Set;

public class AmazonTestNGProject {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("Browser Launched");
    }

    @BeforeMethod
    public void openAmazon() {
        driver.get("https://www.amazon.in");
        System.out.println("Amazon Opened");
    }

    @Test(priority = 1)
    public void searchProduct() {

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox"))
        );

        searchBox.sendKeys("iPhone 15");
        driver.findElement(By.id("nav-search-submit-button")).click();

        wait.until(ExpectedConditions.titleContains("iPhone"));
        Assert.assertTrue(driver.getTitle().contains("iPhone"));

        System.out.println("Search Successful");
    }

    @Test(priority = 2)
    public void clickFirstProductAndValidate() {

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox"))
        );

        searchBox.sendKeys("Samsung S23");
        driver.findElement(By.id("nav-search-submit-button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.s-main-slot div[data-component-type='s-search-result'] h2 a")
        )).click();

        // Switch to new tab
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            driver.switchTo().window(handle);
        }

        WebElement productTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("productTitle"))
        );

        Assert.assertTrue(productTitle.isDisplayed());
        System.out.println("Product: " + productTitle.getText());

        WebElement price = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.a-price-whole"))
        );

        Assert.assertTrue(price.isDisplayed());
        System.out.println("Price Displayed");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
        System.out.println("Browser Closed");
    }
}
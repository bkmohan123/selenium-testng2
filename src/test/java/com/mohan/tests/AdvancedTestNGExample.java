package com.mohan.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AdvancedTestNGExample {

    WebDriver driver;

    // Runs once before all test methods
    @BeforeClass
    public void setupBrowser() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        System.out.println("Browser Launched");
    }

    // Runs before every test method
    @BeforeMethod
    public void openGoogle() {
        driver.get("https://www.google.com");
        System.out.println("Opened Google");
    }

    // Test 1 - Title Verification
    @Test(priority = 1, groups = {"smoke"})
    public void verifyGoogleTitle() {
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        Assert.assertEquals(title, "Google");
    }

    // Test 2 - Search functionality using DataProvider
    @Test(priority = 2, dataProvider = "searchData", groups = {"regression"})
    public void searchTest(String keyword) throws InterruptedException {
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys(keyword);
        Thread.sleep(2000);
        Assert.assertTrue(searchBox.getAttribute("value").contains(keyword));
        System.out.println("Searched for: " + keyword);
    }

    // Test 3 - Verify URL
    @Test(priority = 3, groups = {"smoke", "regression"})
    public void verifyURL() {
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("google"));
        System.out.println("URL Verified");
    }

    // DataProvider
    @DataProvider(name = "searchData")
    public Object[][] getData() {
        return new Object[][] {
                {"Selenium"},
                {"TestNG"},
                {"Automation Testing"}
        };
    }

    // Runs after every test method
    @AfterMethod
    public void clearSearch() {
        driver.navigate().refresh();
        System.out.println("Page Refreshed");
    }

    // Runs once after all tests
    @AfterClass
    public void closeBrowser() {
        driver.quit();
        System.out.println("Browser Closed");
    }
}
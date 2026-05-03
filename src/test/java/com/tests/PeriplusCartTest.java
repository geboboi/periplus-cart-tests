package com.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PeriplusCartTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testAddProductToCart() {
        // Step A: Navigate to https://www.periplus.com/
        driver.get("https://www.periplus.com/");

        // Step B: Enter a login and password
        WebElement signIn = driver.findElement(By.xpath("//*[@id=\"nav-signin-text\"]/a"));
        signIn.click();
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        emailField.sendKeys("gabiejelitaaa01@gmail.com");
        WebElement passwordField = driver.findElement(By.id("ps"));
        passwordField.sendKeys("Wat3r!swim");

        WebElement loginButton = driver.findElement(By.id("button-login"));
        loginButton.click();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.get("https://www.periplus.com/");

        // Step C: Find one product
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("filter_name_desktop")));
        searchBox.sendKeys("Harry Potter");
        searchBox.submit();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("preloader")));
        WebElement firstProduct = wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("/html/body/section/div/div/div[2]/div[1]/div[1]/div")));
        firstProduct.click();

        // Step D: Add one product to the cart
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("preloader")));
        WebElement addToCartButton = wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("/html/body/div[3]/div[1]/div/div/div[3]/div[1]/div[3]/div[1]/button")));
        addToCartButton.click();

        // Step E: Verify that the product has been successfully added to the cart
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("cart_total"), "1"));
        
        WebElement cartBadge = driver.findElement(By.id("cart_total"));
        String cartCountText = cartBadge.getText();

        Assert.assertEquals(cartCountText, "1", "Cart should contain exactly 1 item after adding a product.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
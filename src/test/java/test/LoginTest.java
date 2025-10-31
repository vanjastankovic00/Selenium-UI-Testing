package test;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;



public class LoginTest extends TestBase{
    @Test
    public void validTest(){
        driver.get("https://the-internet.herokuapp.com/login");

        WebElement userName = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement button = driver.findElement(By.xpath("//*[@id=\"login\"]/button"));
        userName.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        button.click();
        WebElement success = driver.findElement(By.xpath("//*[@id=\"flash\"]"));

        Assert.assertTrue(success.getText().contains("You logged into a secure area!"), "Provera da li je korisnik logiran uspesno");
    }

    @Test
    public void invalidUserNameTest(){
        driver.get("https://the-internet.herokuapp.com/login");

        WebElement userName = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement button = driver.findElement(By.xpath("//*[@id=\"login\"]/button"));
        userName.sendKeys("nesto");
        password.sendKeys("nesto123");
        button.click();

        WebElement fail = driver.findElement(By.xpath("//*[@id=\"flash\"]"));

        Assert.assertTrue(fail.getText().contains("Your username is invalid!"), "Provera da li ispisuje da je pogresno unet userName");
    }

    @Test
    public void invalidPasswordTest(){
        driver.get("https://the-internet.herokuapp.com/login");

        WebElement userName = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement button = driver.findElement(By.xpath("//*[@id=\"login\"]/button"));
        userName.sendKeys("tomsmith");
        password.sendKeys("nesto123");
        button.click();

        WebElement fail = driver.findElement(By.xpath("//*[@id=\"flash\"]"));

        Assert.assertTrue(fail.getText().contains("Your password is invalid!"), "Provera da li ispisuje da je pogresno unet password");
    }

    @Test
    public void screenshotFailTest(){
        try{
            driver.get("https://the-internet.herokuapp.com/login");

            WebElement userName = driver.findElement(By.id("username"));
            WebElement password = driver.findElement(By.id("password"));
            WebElement button = driver.findElement(By.xpath("//*[@id=\"login\"]/button"));
            userName.sendKeys("tomsmith");
            password.sendKeys("nesto123");
            button.click();
            WebElement success = driver.findElement(By.xpath("//*[@id=\"flash\"]"));

            Assert.assertTrue(success.getText().contains("You logged into a secure area!"), "Provera da li je korisnik logiran uspesno");
        }catch (AssertionError | Exception e){
            captureScreenshot(driver, "./screenshots/slika.png");
            throw e;
        }
    }



    public static void captureScreenshot(WebDriver driver, String fileName) {
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(screenshot, new File(fileName));
            System.out.println("Screenshot saved as: " + fileName);
        } catch (IOException e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }
    }




}

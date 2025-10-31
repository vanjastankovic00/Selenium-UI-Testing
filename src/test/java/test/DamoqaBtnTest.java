package test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class DamoqaBtnTest extends TestBase{

    @Test
    public void testBtn(){
        boolean klik = false;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://demoqa.com/dynamic-properties");

        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.id("enableAfter")));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", button);

        Assert.assertTrue(button.isEnabled(), "Dugme bi trebalo da se pojavi posle nekog vremena");

        button.click();

        System.out.println("Dugme je kliknuto!");
    }
}

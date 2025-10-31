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

public class DomoqaCheckboxTest extends TestBase{

    @Test
    public void checkboxTest(){
        driver.get("https://demoqa.com/checkbox");

        WebElement toggleButton = driver.findElement(By.cssSelector("button[title='Toggle']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", toggleButton);
        toggleButton.click();

        WebElement desktopToggle = driver.findElement(By.xpath("//*[@id=\"tree-node\"]/ol/li/ol/li[1]/span/label/span[1]"));
        js.executeScript("arguments[0].scrollIntoView(true);", desktopToggle);
        desktopToggle.click();

        WebElement documentsToggle = driver.findElement(By.xpath("//*[@id=\"tree-node\"]/ol/li/ol/li[2]/span/label/span[1]"));

        Assert.assertTrue(desktopToggle.isEnabled(), "Checkbox za desktop je pritisnut.");
        Assert.assertTrue(desktopToggle.isDisplayed(), "Checkbox se prikazuje.");
        Assert.assertFalse(documentsToggle.isSelected(), "Checkbox za documents ne treba da je pritisnut");
    }

}

package test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoqaFormValidateTest extends TestBase{

    @Test
    public void testFormAndValidateOutput() throws InterruptedException {
        driver.get("https://demoqa.com/text-box");

        //Full name
        WebElement fullName = driver.findElement(By.id("userName"));
        fullName.sendKeys("Vanja Stankovic");

        //Email
        WebElement email = driver.findElement(By.id("userEmail"));
        email.sendKeys("nesto@gmail.com");

        //Current Address
        WebElement currentAddress = driver.findElement(By.cssSelector("textarea#currentAddress"));
        currentAddress.sendKeys("nesto 123");

        //Permanent address
        WebElement permanentAddress = driver.findElement(By.xpath("//*[@id=\"permanentAddress\"]"));
        permanentAddress.sendKeys("nesto 1234");

        //Send
        WebElement sendButton = driver.findElement(By.cssSelector("button#submit"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", sendButton);
        Thread.sleep(5000);
        sendButton.click();

        //Output
        WebElement outputFullName = driver.findElement(By.id("name"));
        WebElement outputEmail = driver.findElement(By.id("email"));
        WebElement outputCurrentAddress = driver.findElement(By.cssSelector(".mb-1#currentAddress"));
        WebElement outputPermanentAddress = driver.findElement(By.cssSelector(".mb-1#permanentAddress"));

        Assert.assertTrue(outputFullName.getText().contains("Vanja Stankovic"), "Provera da li je tacno ime");
        Assert.assertTrue(outputEmail.getText().contains("nesto@gmail.com"), "Provera da li je tacan email");
        Assert.assertTrue(outputCurrentAddress.getText().contains("nesto 123"), "Provera da li je tacna trenutna adresa");
        Assert.assertTrue(outputPermanentAddress.getText().contains("nesto 1234"), "Provera da li je tacna trajna adresa");

    }
}

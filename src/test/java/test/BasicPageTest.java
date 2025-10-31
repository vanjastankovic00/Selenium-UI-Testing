package test;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BasicPageTest extends TestBase{

    @Test
    public void verifyTitle(){
        driver.get("https://example.com");
        String title = driver.getTitle();
        System.out.println("Page Title is: " + title);

        Assert.assertEquals(title, "Example Domain", "Page title does not match!");
    }
}

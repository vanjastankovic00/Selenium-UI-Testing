package test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class TableDataTest extends TestBase{

    @Test
    public void tableDataTest(){
        driver.get("https://www.w3schools.com/html/html_tables.asp");

        WebElement table = driver.findElement(By.id("customers"));

        List<WebElement> tableRows = table.findElements(By.tagName("tr"));
        List<String> companyNames = new ArrayList<>();

        for(WebElement row : tableRows){
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", row);
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if(!cells.isEmpty()){
                String companyName = cells.getFirst().getText();
                companyNames.add(companyName);
            }
        }

        System.out.println("Company names: " + companyNames);

        Assert.assertTrue(companyNames.contains("Island Trading"), "Provera da li se Island Trading nalazi u listu kompanija.");
    }

}

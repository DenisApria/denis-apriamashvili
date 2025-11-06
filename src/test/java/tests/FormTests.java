package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTests extends BaseTest {
    @Test
    public void testForm() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("firstName")).sendKeys("Denis");
        driver.findElement(By.id("lastName")).sendKeys("Apria");
        driver.findElement(By.id("userEmail")).sendKeys("denis@example.com");

        driver.findElement(By.xpath("//label[contains(text(),'Male')]")).click();
        driver.findElement(By.id("userNumber")).sendKeys("1231212121");

        WebElement subjectInput = driver.findElement(By.id("subjectsInput"));
        js.executeScript("arguments[0].scrollIntoView(true);", subjectInput);
        subjectInput.sendKeys("Computer Science");
        subjectInput.sendKeys(Keys.ENTER);

        driver.findElement(By.xpath("//label[contains(text(),'Sports')]")).click();

        driver.findElement(By.id("currentAddress")).sendKeys("Adam's Micro-District");

        WebElement selectState = driver.findElement(By.id("react-select-3-input"));
        selectState.sendKeys("Haryana");
        selectState.sendKeys(Keys.ENTER);

        WebElement selectCity = driver.findElement(By.id("react-select-4-input"));
        selectCity.sendKeys("Karnal");
        selectCity.sendKeys(Keys.ENTER);

        driver.findElement(By.id("submit")).click();

        WebElement modal = driver.findElement(By.cssSelector(".modal-content"));
        Assert.assertTrue(modal.isDisplayed());

        String modalText = modal.getText();
        String[] expectedValues = {
                "Denis", "Apria", "denis@example.com", "Male",
                "1231212121", "06 November,2025", "Computer Science",
                "Sports", "Adam's Micro-District", "Haryana", "Karnal"
        };
        for (String value : expectedValues) {
            Assert.assertTrue(modalText.contains(value));
        }
    }
}

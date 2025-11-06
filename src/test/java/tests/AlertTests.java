package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTests extends BaseTest {
    @Test
    public void testAlert() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        driver.findElement(By.cssSelector("a[href='#Textbox']")).click();
        driver.findElement(By.cssSelector("button.btn.btn-info")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.sendKeys("Denis Apriamashvili");
        alert.accept();

        String result = driver.findElement(By.id("demo1")).getText();
        Assert.assertTrue(result.contains("Denis Apriamashvili"));
    }
}

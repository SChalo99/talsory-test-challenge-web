package com.challenge.steps;

import com.challenge.page.MainScreen;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainScreenStep {
    private WebDriver driver;

    public MainScreenStep(WebDriver driver) {
        this.driver = driver;
    }

    public void escribirPlaca(String plate){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(MainScreen.plateInput));
        WebElement input = driver.findElement(MainScreen.plateInput);
        WebElement btn = driver.findElement(MainScreen.cotizarBtn);
        input.sendKeys(plate);
        btn.click();
    }
}

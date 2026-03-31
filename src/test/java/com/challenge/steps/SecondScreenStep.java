package com.challenge.steps;

import com.challenge.page.SecondScreen;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SecondScreenStep {
    private WebDriver driver;

    public SecondScreenStep(WebDriver driver) {
        this.driver = driver;
    }

    public void clickPlan(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(SecondScreen.planBtn));
        WebElement btn = driver.findElement(SecondScreen.planBtn);
        btn.click();
    }

    public void clickContinuar(){
        WebElement btn = driver.findElement(SecondScreen.continueBtn);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(btn));
        btn.click();
    }
}

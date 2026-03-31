package com.challenge.steps;

import com.challenge.page.SecondScreen;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SecondScreenStep {
    private WebDriver driver;
    private SecondScreen secondScreen;

    public SecondScreenStep(WebDriver driver) {
        this.driver = driver;
    }

    public void clickPlan(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOf(secondScreen.planBtn));
        secondScreen.planBtn.click();
    }

    public void clickContinuar(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(secondScreen.planBtn));
        secondScreen.continueBtn.click();
    }
}

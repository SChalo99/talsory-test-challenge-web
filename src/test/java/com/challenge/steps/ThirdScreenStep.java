package com.challenge.steps;

import com.challenge.page.ThirdScreen;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.challenge.core.DriverManager.screenShot;

public class ThirdScreenStep {

    private WebDriver driver;
    private ThirdScreen thirdScreen;

    public ThirdScreenStep(WebDriver driver) {
        this.driver = driver;
    }

    public String resumenTitulo(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOf(thirdScreen.title));
        return thirdScreen.title.getText();
    }

    public void tomarCaptura(){
        screenShot();
    }
}

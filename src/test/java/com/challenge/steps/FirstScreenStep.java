package com.challenge.steps;

import com.challenge.page.FirstScreen;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FirstScreenStep {
    private WebDriver driver;
    private FirstScreen firstScreen;

    public FirstScreenStep(WebDriver driver) {
        this.driver = driver;
    }

    public void clickEditar(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOf(firstScreen.editButton));
        firstScreen.editButton.click();
    }

    public void escribirMarca(String make){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOf(firstScreen.makeInput));
        firstScreen.makeInput.sendKeys(make);
    }

    public void escribirModelo(String model){
        firstScreen.modelInput.sendKeys(model);
    }

    public String infoVehiculo(){
        return firstScreen.carInfo.getText();
    }
}

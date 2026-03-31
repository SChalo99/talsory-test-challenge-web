package com.challenge.steps;

import com.challenge.page.ThirdScreen;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.challenge.core.DriverManager.screenShot;

public class ThirdScreenStep {

    private WebDriver driver;

    public ThirdScreenStep(WebDriver driver) {
        this.driver = driver;
    }

    public String resumenTitulo(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(ThirdScreen.title));
        WebElement title = driver.findElement(ThirdScreen.title);

        return title.getText();
    }

    public String resumenPrecio(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(ThirdScreen.price));
        WebElement price = driver.findElement(ThirdScreen.price);

        return price.getText();
    }
    public void tomarCaptura(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(ThirdScreen.formInput));
        screenShot();
    }
}

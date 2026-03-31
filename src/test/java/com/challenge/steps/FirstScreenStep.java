package com.challenge.steps;

import com.challenge.page.FirstScreen;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class FirstScreenStep {
    private WebDriver driver;

    public FirstScreenStep(WebDriver driver) {
        this.driver = driver;
    }

    public void clickEditar(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(FirstScreen.editButton));
        WebElement btn = driver.findElement(FirstScreen.editButton);

        btn.click();
    }

    public void escribirMarca(String make){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(FirstScreen.makeInput));
        WebElement input = driver.findElement(FirstScreen.makeInput);
        input.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/div[1]/section/div[2]/div[5]/div/div[1]/div[2]/div[3]/div[2]")));

        driver.findElement(By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/div[1]/section/div[2]/div[5]/div/div[1]/div[2]/div[3]/div[1]/input")).click();
        driver.findElement(By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/div[1]/section/div[2]/div[5]/div/div[1]/div[2]/div[3]/div[1]/input")).sendKeys(make);
    }

    public void seleccionarMarca(String make){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/div[1]/section/div[2]/div[5]/div/div[1]/div[2]/div[3]/div[2]/div[text()='" + make + "']")));

        WebElement makeElement = driver.findElement(
                By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/div[1]/section/div[2]/div[5]/div/div[1]/div[2]/div[3]/div[2]/div[text()='" + make + "']")
        );

        if(makeElement.isDisplayed()){
            makeElement.click();
        }
    }

    public void escribirModelo(String model){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(FirstScreen.modelInput));
        WebElement input = driver.findElement(FirstScreen.modelInput);
        input.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/div[1]/section/div[2]/div[5]/div/div[1]/div[3]/div[3]")));

        WebElement search = driver.findElement(By.xpath("//*[@id=\"__layout\"]/section/div[1]/section/div[1]/section/div[2]/div[5]/div/div[1]/div[3]//input[contains(@placeholder,'buscar')]"));
        search.click();
        search.sendKeys(model);

    }

    public void seleccionarModelo(String model){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"__layout\"]//div[contains(@class,'grid')]//div[text()='" + model + "']")));

        WebElement modelElement = driver.findElement(
                By.xpath("//*[@id=\"__layout\"]//div[contains(@class,'grid')]//div[text()='" + model + "']")
        );

        if (modelElement.isDisplayed()) {
                wait.until(ExpectedConditions.elementToBeClickable(modelElement));
                modelElement.click();
            }

    }

    public int obtenerMarcas(String make){

        By list = By.xpath("//*[@id=\"__layout\"]//div[contains(@class,'grid')]");


        List<WebElement> listElements = driver.findElement(list).findElements(By.xpath("..//div[normalize-space()='" + make + "']"));
        return listElements.size();
    }

    public boolean obtenerModelos(String model){

        By grid = By.xpath("//*[@id=\"__layout\"]//div[contains(@class,'grid')]");
        List<WebElement> listElements = driver.findElement(grid).findElements(By.xpath(".//div[normalize-space()='" + model + "']"));

        return listElements.isEmpty();
    }

    public boolean btnIsDisable(){
        return !driver.findElement(FirstScreen.okButton).isEnabled();
    }


    public String infoVehiculo(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(FirstScreen.okButton));
        driver.findElement(FirstScreen.okButton).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(FirstScreen.modal));
        WebElement carInfo = driver.findElement(FirstScreen.carInfo);
        return carInfo.getText();
    }
}

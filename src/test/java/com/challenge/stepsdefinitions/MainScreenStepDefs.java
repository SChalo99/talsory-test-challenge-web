package com.challenge.stepsdefinitions;

import com.challenge.steps.MainScreenStep;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Y;
import org.openqa.selenium.WebDriver;

import static com.challenge.core.DriverManager.getDriver;

public class MainScreenStepDefs {
    private WebDriver driver;

    @Dado("que ingreso a la página de interseguro")
    public void queIngresoALaPáginaDeInterseguro() {
        driver = getDriver();
        driver.get("https://test.interseguro.pe/soat-digital/");
    }

    @Y("que ingreso la placa {string}")
    public void queIngresoLaPlaca(String arg0) {
        MainScreenStep mainScreen = new MainScreenStep(this.driver);
        mainScreen.escribirPlaca(arg0);
    }
}

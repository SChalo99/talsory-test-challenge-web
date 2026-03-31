package com.challenge.stepsdefinitions;

import com.challenge.steps.SecondScreenStep;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Y;
import org.openqa.selenium.WebDriver;

import static com.challenge.core.DriverManager.getDriver;

public class SecondScreenStepdefs {

    private WebDriver driver;

    @Cuando("hago click en el botón del paquete de SOAT más económico")
    public void hagoClickEnElBotónDelPaqueteDeSOATMásEconómico() {
        this.driver = getDriver();
        SecondScreenStep step = new SecondScreenStep(this.driver);
        step.clickPlan();
    }

    @Y("hago click en el botón Continuar")
    public void hagoClickEnElBotónContinuar() {
        SecondScreenStep step = new SecondScreenStep(this.driver);
        step.clickContinuar();
    }
}

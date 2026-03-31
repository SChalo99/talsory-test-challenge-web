package com.challenge.stepsdefinitions;

import com.challenge.steps.ThirdScreenStep;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import static com.challenge.core.DriverManager.getDriver;

public class ThirdScreenStepdefs {
    private WebDriver driver;

    @Entonces("verifico que me encuentro en la pantalla {string}")
    public void verificoQueMeEncuentroEnLaPantalla(String arg0) {
        this.driver = getDriver();
        ThirdScreenStep step = new ThirdScreenStep(this.driver);
        String titulo = step.resumenTitulo();
        Assert.assertTrue(titulo.contains(arg0));
    }

    @Y("realizo captura de pantalla")
    public void realizoCapturaDePantalla() {
        ThirdScreenStep step = new ThirdScreenStep(this.driver);
        step.tomarCaptura();
    }

    @Y("verifico que el precio sea {string}")
    public void verificoQueElPrecioSea(String arg0) {
        ThirdScreenStep step = new ThirdScreenStep(this.driver);
        String price = step.resumenPrecio();
        Assert.assertTrue(price.contains(arg0));
    }
}

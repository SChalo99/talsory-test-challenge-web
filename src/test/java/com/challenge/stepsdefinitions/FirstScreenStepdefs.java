package com.challenge.stepsdefinitions;

import com.challenge.steps.FirstScreenStep;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import static com.challenge.core.DriverManager.getDriver;

public class FirstScreenStepdefs {

    private WebDriver driver;

    @Cuando("edito la marca del auto {string}")
    public void editoLaMarcaDelAuto(String arg0) {
        FirstScreenStep step = new FirstScreenStep(this.driver);
        step.escribirMarca(arg0);
    }

    @Y("edito el modelo del auto {string}")
    public void editoElModeloDelAuto(String arg0) {
        FirstScreenStep step = new FirstScreenStep(this.driver);
        step.escribirModelo(arg0);
    }

    @Entonces("verifico que la información del vehículo sea {string} {string}")
    public void verificoQueLaInformaciónDelVehículoSea(String arg0, String arg1) {
        FirstScreenStep step = new FirstScreenStep(this.driver);
        String infoVehiculo = step.infoVehiculo();
        String expected = arg0 + " " + arg1;
        Assert.assertEquals(expected, infoVehiculo);
    }

    @Dado("hago click en el botón editar")
    public void hagoClickEnElBotónEditar() {
        this.driver = getDriver();
        FirstScreenStep step = new FirstScreenStep(this.driver);
        step.clickEditar();
    }
}

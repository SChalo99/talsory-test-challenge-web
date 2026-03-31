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
        step.seleccionarMarca(arg0);
    }

    @Y("edito el modelo del auto {string}")
    public void editoElModeloDelAuto(String arg0) {
        FirstScreenStep step = new FirstScreenStep(this.driver);
        step.escribirModelo(arg0);
        step.seleccionarModelo(arg0);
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

    @Entonces("verifico que no hay marcas con ese nombre {string}")
    public void verificoQueNoHayMarcasConEseNombre(String arg0) {
        FirstScreenStep step = new FirstScreenStep(this.driver);
        int numMarcas = step.obtenerMarcas(arg0);
        Assert.assertEquals(0,numMarcas);
    }

    @Cuando("edito el modelo del auto {string} incorrecto")
    public void editoElModeloDelAutoIncorrecto(String arg0) {
        FirstScreenStep step = new FirstScreenStep(this.driver);
        step.escribirModelo(arg0);
    }

    @Entonces("verifico que no hay modelos con ese nombre {string}")
    public void verificoQueNoHayModelosConEseNombre(String arg0) {
        FirstScreenStep step = new FirstScreenStep(this.driver);
        boolean isEmpty = step.obtenerModelos(arg0);
        Assert.assertTrue("Es vacio",isEmpty);
    }

    @Y("el botón continuar esta desabilitado")
    public void elBotónContinuarEstaDesabilitado() {
        FirstScreenStep step = new FirstScreenStep(this.driver);
        boolean isDisable = step.btnIsDisable();
        Assert.assertTrue("Es desabilitado",isDisable);
    }

    @Cuando("edito la marca del auto {string} incorrecto")
    public void editoLaMarcaDelAutoIncorrecto(String arg0) {
        FirstScreenStep step = new FirstScreenStep(this.driver);
        step.escribirModelo(arg0);
    }
}

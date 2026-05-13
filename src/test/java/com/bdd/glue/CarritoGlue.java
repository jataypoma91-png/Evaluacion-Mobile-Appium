package com.bdd.glue;

import com.bdd.step.CarritoCompraStep;
import com.mobile.ManageScenario;
import com.mobile.MobileDriverManager;
import com.mobile.Util;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CarritoGlue {

    @Steps
    private CarritoCompraStep carritoCompraStep;

    private Scenario scenario;

    @Before
    public void beforeScenario(Scenario scenario) {
        this.scenario = scenario;
        ManageScenario.setScenario(this.scenario);
        MobileDriverManager.setMobileDriver();
    }

    @After
    public void afterScenario() {
        try {
            if (scenario.isFailed() && MobileDriverManager.getDriver() != null) {
                Util.takeScreenShoot();
            }
        } catch (Exception e) {
            System.out.println("Screenshot error: " + e.getMessage());
        }
        MobileDriverManager.quitDriver();
    }

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicaciónDeSauceLabs() {
        if (MobileDriverManager.getDriver() == null) {
            MobileDriverManager.setMobileDriver();
        }

        new WebDriverWait(MobileDriverManager.getDriver(), 20)
                .until(driver -> ((AppiumDriver) driver).getSessionId() != null);
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {

        carritoCompraStep.validarProducto();

      //  System.out.println("ENTRO AL STEP GALERIA");
    }
    @When("agrego {string} del siguiente producto {string}")
    public void agregoDelSiguienteProducto(String unidades, String producto) {

        carritoCompraStep.seleccionarProducto(producto);
        carritoCompraStep.validarProductoSeleccionado(producto);
        carritoCompraStep.validarCantidadUnidades(unidades);
        carritoCompraStep.btnAdd();
        carritoCompraStep.clickCart();
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        carritoCompraStep.ingresoCarrito();
    }
}

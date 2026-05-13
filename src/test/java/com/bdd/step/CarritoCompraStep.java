package com.bdd.step;

import com.bdd.view.CarritoView;
import com.mobile.Util;
import net.thucydides.core.annotations.Step;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

public class CarritoCompraStep {

    @Steps
    private CarritoView carritoView;

    @Step
    public void validarProducto() {
        Assert.assertTrue(
                "No mostro producto",
                carritoView.productosVisibles()
        );
 Util.takeScreenShoot();
    }

    @Step
    public void seleccionarProducto(String producto) {
        carritoView.clicProductoUno(producto);
    }

    @Step
    public void validarProductoSeleccionado(String producto) {
        Assert.assertTrue(
                "No se encontró el producto: " + producto,
                carritoView.obtnerProductos(producto));
    }

    @Step
    public void validarCantidadUnidades(String unidades) {
        carritoView.Unidades(unidades);
    }

    @Step
    public void btnAdd() {
        carritoView.btnAgregar();
    }

    @Step
    public void clickCart() {
        carritoView.clickCarrito();
    }

    @Step
    public void ingresoCarrito() {
        Assert.assertTrue(
                "No se visualiza My Cart",
                carritoView.tituloCarrito()
        );

        Util.takeScreenShoot();
    }
}

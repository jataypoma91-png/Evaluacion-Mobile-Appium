package com.bdd.view;

import com.mobile.MobileBase;

import com.mobile.MobileDriverManager;
import com.mobile.Util;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

import static com.mobile.MobileDriverManager.getDriver;

public class CarritoView extends MobileBase {

    private List<WebElement> productos;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noTV")
    private WebElement unidadesProductoUno;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement botonAgregar;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartIV")
    private WebElement clickCarrito;

    @AndroidFindBy(xpath = "//android.widget.ScrollView[@content-desc=\"Manages scrolling of views in given screen\"]/android.widget.TextView")
    private WebElement txtCarrito;



    public boolean productosVisibles(){
        WebDriverWait wait = new WebDriverWait(getDriver(), 10
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("com.saucelabs.mydemoapp.android:id/productTV")
                )
        ).isDisplayed();
    }

    public void clicProductoUno(String producto){
        WebDriverWait wait = new WebDriverWait(getDriver(), 10);

        WebElement productoSeleccionado = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//android.widget.ImageView[@content-desc='" + producto + "']")
                )
        );

        Util.takeScreenShoot();

        productoSeleccionado.click();
    }

    public boolean obtnerProductos(String nombreProducto){

        String xpath = "//*[@resource-id='com.saucelabs.mydemoapp.android:id/productTV']";

        WebDriverWait wait = new WebDriverWait(getDriver(), 20);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))
        );

        String actual = getMobileElementByXPath(xpath).getText();

        return actual.equals(nombreProducto);
    }

    public void Unidades(String unidades){

        String xpath = "//*[@resource-id='com.saucelabs.mydemoapp.android:id/noTV']";
        WebDriverWait wait = new WebDriverWait(getDriver(),10);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        String actual = getMobileElementByXPath(xpath).getText();
        Assert.assertEquals(unidades, actual);
    }

    public void btnAgregar(){
        WebDriverWait wait = new WebDriverWait(
                getDriver(),15);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.saucelabs.mydemoapp.android:id/cartBt")
        )).click();

        Util.takeScreenShoot();
    }

    public void clickCarrito(){
        WebDriverWait wait = new WebDriverWait(MobileDriverManager.getDriver(), 10);

        By carrito = By.id("com.saucelabs.mydemoapp.android:id/cartIV");

        wait.until(ExpectedConditions.visibilityOfElementLocated(carrito));
        wait.until(ExpectedConditions.elementToBeClickable(carrito));

        MobileDriverManager.getDriver().findElement(carrito).click();
    }

    public boolean tituloCarrito(){
        By carritoTitulo = By.xpath(
                "//android.widget.ScrollView[@content-desc='Manages scrolling of views in given screen']/android.view.ViewGroup/android.widget.TextView"
        );

        WebDriverWait wait = new WebDriverWait(MobileDriverManager.getDriver(), 10);

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(carritoTitulo)
        ).isDisplayed();
    }

}

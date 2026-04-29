package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutOverviewPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CheckoutOverviewPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public boolean esLaPantallaDeResumenDeCompraVisible(){
        try{
            WebElement tituloPantallaCheckout = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text=\"Checkout\"]")
                    ));
            return tituloPantallaCheckout.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public boolean esLaSeccionResumenDelPedidoVisible(){
        try{
            WebElement seccionResumen = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text=\"Resumen del pedido\"]")
                    ));
            return seccionResumen.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public String obtenerTotalDelPedido(){
        try{
            WebElement etiquetaTotal = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,\"S/.\") and not(contains(@text,\"Subtotal\"))]")
                    ));
            return etiquetaTotal.getText();
        } catch (Exception e){
            return "";
        }
    }

    public void confirmarLaCompra(){
        WebElement botonConfirmarCompra = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text=\"Confirmar Compra\"]")
        ));
        botonConfirmarCompra.click();
    }
}

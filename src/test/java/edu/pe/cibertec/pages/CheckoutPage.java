package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public void procederAlCheckoutDesdeElCarrito(){
        WebElement botonProcederAlPago = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text=\"Proceder al Pago\"]")
        ));
        botonProcederAlPago.click();
    }

    public void intentarProcederAlCheckoutConCarritoVacio(){
        try{
            procederAlCheckoutDesdeElCarrito();
        } catch (Exception e){
        }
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

    public void confirmarLaCompra(){
        WebElement botonConfirmarCompra = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text=\"Confirmar Compra\"]")
        ));
        botonConfirmarCompra.click();
    }

    public boolean esElMensajeDeCompraExitosaVisible(){
        try{
            WebElement mensajeCompraExitosa = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,\"Pedido Confirmado\") or contains(@text,\"Gracias por tu compra\")]")
                    ));
            return mensajeCompraExitosa.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public boolean esElMensajeDeCarritoVacioVisible(){
        try{
            WebElement mensajeCarritoVacio = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text=\"Tu carrito está vacío\"]")
                    ));
            return mensajeCarritoVacio.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }
}

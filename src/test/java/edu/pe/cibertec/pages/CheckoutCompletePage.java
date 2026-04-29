package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutCompletePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CheckoutCompletePage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public boolean esLaPantallaDePedidoConfirmadoVisible(){
        try{
            WebElement etiquetaPedidoConfirmado = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,\"Pedido Confirmado\")]")
                    ));
            return etiquetaPedidoConfirmado.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public boolean esElMensajeDeAgradecimientoVisible(){
        try{
            WebElement mensajeAgradecimiento = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,\"Gracias por tu compra\")]")
                    ));
            return mensajeAgradecimiento.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public boolean esElMensajeDeCompraExitosaVisible(){
        return esLaPantallaDePedidoConfirmadoVisible() || esElMensajeDeAgradecimientoVisible();
    }

    public String obtenerNumeroDePedido(){
        try{
            WebElement etiquetaNumeroDePedido = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[starts-with(@text,\"ORD-\")]")
                    ));
            return etiquetaNumeroDePedido.getText();
        } catch (Exception e){
            return "";
        }
    }

    public void clickSeguirComprando(){
        WebElement botonSeguirComprando = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text=\"Seguir comprando\"]")
        ));
        botonSeguirComprando.click();
    }
}

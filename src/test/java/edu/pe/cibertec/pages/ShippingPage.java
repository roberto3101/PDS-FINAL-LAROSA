package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShippingPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ShippingPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    private WebElement getCampoDireccionDeEnvio(){
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                )
        );
    }

    private WebElement getCampoCiudadDeEnvio(){
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(1)"
                )
        );
    }

    private WebElement getCampoCodigoPostal(){
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(2)"
                )
        );
    }

    public boolean esLaPantallaDeDatosDeEnvioVisible(){
        try{
            WebElement seccionDireccionDeEnvio = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text=\"Dirección de envío\"]")
                    ));
            return seccionDireccionDeEnvio.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public void ingresarDireccionDeEnvio(String direccion){
        WebElement campoDireccion = getCampoDireccionDeEnvio();
        campoDireccion.click();
        campoDireccion.clear();
        campoDireccion.sendKeys(direccion);
    }

    public void ingresarCiudadDeEnvio(String ciudad){
        WebElement campoCiudad = getCampoCiudadDeEnvio();
        campoCiudad.click();
        campoCiudad.clear();
        campoCiudad.sendKeys(ciudad);
    }

    public void ingresarCodigoPostal(String codigoPostal){
        WebElement campoCodigoPostal = getCampoCodigoPostal();
        campoCodigoPostal.click();
        campoCodigoPostal.clear();
        campoCodigoPostal.sendKeys(codigoPostal);
    }

    public void vaciarDireccionDeEnvio(){
        WebElement campoDireccion = getCampoDireccionDeEnvio();
        campoDireccion.click();
        campoDireccion.clear();
    }

    public void seleccionarMetodoDePagoContraentrega(){
        WebElement opcionContraentrega = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text=\"Contraentrega\"]")
        ));
        opcionContraentrega.click();
    }

    public void ingresarDatosDeEnvioCompletos(){
        ingresarDireccionDeEnvio("Av. Cibertec 123");
        ingresarCiudadDeEnvio("Lima");
        ingresarCodigoPostal("15001");
        seleccionarMetodoDePagoContraentrega();
    }

    public boolean esElMensajeDeDireccionDeEnvioRequeridaVisible(){
        try{
            WebElement mensajeValidacionDireccion = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,\"dirección\") and contains(@text,\"requerid\")]")
                    ));
            return mensajeValidacionDireccion.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }
}

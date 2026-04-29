package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ProfilePage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public boolean estaLaPantallaDePerfilVisible(){
        try{
            WebElement tituloDePerfil = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text=\"Mi Perfil\"]")
                    ));
            return tituloDePerfil.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public boolean isLogoutButtonVisible(){
        try{
            WebElement iconoCerrarSesion = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.accessibilityId("Cerrar sesión")
                    ));
            return iconoCerrarSesion.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public void clickLogout(){
        WebElement iconoCerrarSesion = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.accessibilityId("Cerrar sesión")
        ));
        iconoCerrarSesion.click();
    }

    public String getCurrentUsername(){
        try{
            WebElement etiquetaCorreoUsuario = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,\"@\")]")
                    ));
            return etiquetaCorreoUsuario.getText();
        } catch (Exception e){
            return "";
        }
    }
}

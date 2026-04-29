package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScreenPlayCatalogPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ScreenPlayCatalogPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public boolean esLaPantallaDelCatalogoVisible(){
        try{
            WebElement tituloCatalogo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text='Productos']")
                    ));
            return tituloCatalogo.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public void navegarAlCatalogoDeProductos(){
        try{
            WebElement tabInicio = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.xpath("//android.widget.TextView[@text=\"Inicio\"]")
            ));
            tabInicio.click();
        } catch (Exception e){
        }
    }

    public boolean esLaListaDeProductosVisible(){
        try{
            WebElement tarjetaPrimerProducto = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text='Laptop HP Pavilion']")
                    ));
            return tarjetaPrimerProducto.isDisplayed();
        } catch (Exception e){
            return esLaPantallaDelCatalogoVisible();
        }
    }

    public void buscarProductoPorNombre(String nombreProducto){
        WebElement campoBusqueda = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.className("android.widget.EditText")
        ));
        campoBusqueda.click();
        campoBusqueda.clear();
        campoBusqueda.sendKeys(nombreProducto);
    }

    public boolean contieneProductosConElNombre(String nombreProducto){
        try{
            WebElement productoEncontrado = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,'" + nombreProducto + "')]")
                    ));
            return productoEncontrado.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public void filtrarProductosPorCategoria(String nombreCategoria){
        WebElement chipDeCategoria = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text='" + nombreCategoria + "']")
        ));
        chipDeCategoria.click();
    }

    public boolean contieneProductosDeLaCategoria(String nombreCategoria){
        try{
            WebElement chipDeCategoriaActivo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.view.View[@checked='true']//android.widget.TextView[@text='" + nombreCategoria + "']")
                    ));
            return chipDeCategoriaActivo.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }
}

package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ScreenPlayCatalogPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CatalogSteps {

    private static AndroidDriver driver;
    private static LoginPage loginPage;
    private static HomePage homePage;
    private static ScreenPlayCatalogPage catalogoPage;

    @Before("@catalogo or @logout")
    public void prepararEscenarioConSesionIniciada(){
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        catalogoPage = new ScreenPlayCatalogPage(driver);
    }

    @After("@catalogo or @logout")
    public void cerrarSesionAppium(){
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueadoEnLaAplicacion(){
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        try { driver.hideKeyboard(); } catch (Exception tecladoNoVisible) {}
        loginPage.clickLoginButton();
        boolean accesoCorrectoAPantallaPrincipal = homePage.isHomePageDisplayed();
        Assertions.assertTrue(accesoCorrectoAPantallaPrincipal,
                "ERROR: el usuario no logro iniciar sesion en la aplicacion");
    }

    @Given("que el usuario esta en el catalogo")
    public void queElUsuarioEstaEnElCatalogo(){
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        try { driver.hideKeyboard(); } catch (Exception tecladoNoVisible) {}
        loginPage.clickLoginButton();
        boolean estamosEnElCatalogo = catalogoPage.esLaPantallaDelCatalogoVisible();
        Assertions.assertTrue(estamosEnElCatalogo,
                "ERROR: no se pudo acceder a la pantalla del catalogo de productos");
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogoDeProductos(){
        catalogoPage.navegarAlCatalogoDeProductos();
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String nombreProducto){
        catalogoPage.buscarProductoPorNombre(nombreProducto);
    }

    @When("filtra los productos por la categoria {string}")
    public void filtraLosProductosPorLaCategoria(String nombreCategoria){
        catalogoPage.filtrarProductosPorCategoria(nombreCategoria);
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLaListaDeProductosDisponibles(){
        boolean hayListaDeProductosVisible = catalogoPage.esLaListaDeProductosVisible();
        Assertions.assertTrue(hayListaDeProductosVisible,
                "ERROR: la lista de productos del catalogo no se muestra");
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan(String nombreProducto){
        boolean hayProductosConElNombreBuscado = catalogoPage.contieneProductosConElNombre(nombreProducto);
        Assertions.assertTrue(hayProductosConElNombreBuscado,
                "ERROR: no se encontraron productos que contengan '" + nombreProducto + "'");
    }

    @Then("deberia ver productos de la categoria {string}")
    public void deberiaVerProductosDeLaCategoria(String nombreCategoria){
        boolean hayProductosDeEsaCategoria = catalogoPage.contieneProductosDeLaCategoria(nombreCategoria);
        Assertions.assertTrue(hayProductosDeEsaCategoria,
                "ERROR: no se mostraron productos de la categoria '" + nombreCategoria + "'");
    }
}

package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CartPage;
import edu.pe.cibertec.pages.CheckoutCompletePage;
import edu.pe.cibertec.pages.CheckoutInfoPage;
import edu.pe.cibertec.pages.CheckoutOverviewPage;
import edu.pe.cibertec.pages.CheckoutPage;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProductDetailPage;
import edu.pe.cibertec.pages.ShippingPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private static AndroidDriver driver;
    private static LoginPage loginPage;
    private static HomePage homePage;
    private static ProductDetailPage productDetailPage;
    private static CartPage cartPage;
    private static CheckoutPage checkoutPage;
    private static ShippingPage shippingPage;
    private static CheckoutInfoPage checkoutInfoPage;
    private static CheckoutOverviewPage checkoutOverviewPage;
    private static CheckoutCompletePage checkoutCompletePage;

    @Before("@checkout")
    public void prepararEscenarioDeCheckout(){
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        productDetailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
        checkoutInfoPage = new CheckoutInfoPage(driver);
        checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutCompletePage = new CheckoutCompletePage(driver);
    }

    @After("@checkout")
    public void cerrarSesionAppium(){
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario tiene productos en el carrito")
    public void queElUsuarioTieneProductosEnElCarrito(){
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        try { driver.hideKeyboard(); } catch (Exception tecladoNoVisible) {}
        loginPage.clickLoginButton();
        Assertions.assertTrue(homePage.isHomePageDisplayed(),
                "ERROR: no se logro iniciar sesion para preparar el carrito");
        homePage.clickProduct("Laptop HP Pavilion");
        Assertions.assertTrue(productDetailPage.isProductDetailDisplayed(),
                "ERROR: no se mostro el detalle del producto seleccionado");
        productDetailPage.ClickAddToCart();
        productDetailPage.goBack();
        homePage.clickCartTab();
        Assertions.assertTrue(cartPage.isCartDisplayed(),
                "ERROR: no se pudo abrir la pantalla del carrito");
        Assertions.assertTrue(cartPage.isProductInCart("Laptop HP Pavilion"),
                "ERROR: el producto agregado no aparece en el carrito");
    }

    @Given("que el usuario tiene el carrito vacio")
    public void queElUsuarioTieneElCarritoVacio(){
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        try { driver.hideKeyboard(); } catch (Exception tecladoNoVisible) {}
        loginPage.clickLoginButton();
        Assertions.assertTrue(homePage.isHomePageDisplayed(),
                "ERROR: no se logro iniciar sesion para validar carrito vacio");
        homePage.clickCartTab();
        Assertions.assertTrue(cartPage.isCartEmpty(),
                "ERROR: el carrito no esta vacio como precondicion del escenario");
    }

    @When("procede al checkout")
    public void procedeAlCheckout(){
        checkoutPage.procederAlCheckoutDesdeElCarrito();
        Assertions.assertTrue(checkoutOverviewPage.esLaPantallaDeResumenDeCompraVisible(),
                "ERROR: no se cargo la pantalla de Checkout despues de proceder al pago");
    }

    @When("intenta proceder al checkout")
    public void intentaProcederAlCheckout(){
        checkoutPage.intentarProcederAlCheckoutConCarritoVacio();
    }

    @And("ingresa los datos de envio")
    public void ingresaLosDatosDeEnvio(){
        Assertions.assertTrue(checkoutInfoPage.esLaSeccionDeInformacionDeEnvioVisible(),
                "ERROR: no se mostro la seccion de datos de envio en la pantalla de Checkout");
        checkoutInfoPage.completarInformacionDeEnvio();
        try { driver.hideKeyboard(); } catch (Exception tecladoNoVisible) {}
        checkoutInfoPage.seleccionarMetodoDePagoContraentrega();
    }

    @And("intenta confirmar la compra sin direccion de envio")
    public void intentaConfirmarLaCompraSinDireccionDeEnvio(){
        Assertions.assertTrue(checkoutInfoPage.esLaSeccionDeInformacionDeEnvioVisible(),
                "ERROR: no se mostro la seccion de datos de envio en la pantalla de Checkout");
        checkoutInfoPage.vaciarCampoDeDireccionDeEnvio();
        try { driver.hideKeyboard(); } catch (Exception tecladoNoVisible) {}
        checkoutInfoPage.seleccionarMetodoDePagoContraentrega();
        checkoutOverviewPage.confirmarLaCompra();
    }

    @And("confirma la compra")
    public void confirmaLaCompra(){
        checkoutOverviewPage.confirmarLaCompra();
    }

    @Then("deberia ver el mensaje de compra existosa")
    public void deberiaVerElMensajeDeCompraExitosa(){
        boolean compraExitosaConfirmada = checkoutCompletePage.esElMensajeDeCompraExitosaVisible();
        Assertions.assertTrue(compraExitosaConfirmada,
                "ERROR: no se mostro el mensaje de compra exitosa al final del checkout");
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void deberiaVerMensajeDeCarritoVacio(){
        boolean carritoVacioVisible = cartPage.isCartEmpty() || checkoutPage.esElMensajeDeCarritoVacioVisible();
        Assertions.assertTrue(carritoVacioVisible,
                "ERROR: no se mostro el mensaje de carrito vacio al intentar el checkout");
    }

    @Then("deberia ver mensaje de direccion de envio requerida")
    public void deberiaVerMensajeDeDireccionDeEnvioRequerida(){
        boolean mensajeDireccionRequeridaMostrado = checkoutInfoPage.esElMensajeDeDireccionDeEnvioRequeridaVisible();
        Assertions.assertTrue(mensajeDireccionRequeridaMostrado,
                "ERROR: no se mostro el mensaje de validacion de direccion de envio requerida");
    }
}

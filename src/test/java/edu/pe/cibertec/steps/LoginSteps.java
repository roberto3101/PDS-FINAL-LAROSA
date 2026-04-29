package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps {

    private static AndroidDriver driver;
    private static LoginPage loginPage;
    private static HomePage homePage;

    @Before
    public void setUp(){
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        Assertions.assertNotNull(driver,
                "ERROR: el driver de Appium no se inicializo correctamente en el setup");
        Assertions.assertNotNull(loginPage,
                "ERROR: el LoginPage no se inicializo correctamente en el setup");
    }

    @After
    public void tearDown(){
        AppiumConfig.quitDriver();
        driver = null;
        loginPage = null;
        homePage = null;
    }

    @Given("que el usuario esta en la pantalla de login")
    public void queElUsuarioEstaEnLaPantallaDeLogin(){
        boolean estamosEnLaPantallaDeLogin = false;
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement campoEmailDeLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                    )
            ));
            estamosEnLaPantallaDeLogin = campoEmailDeLogin.isDisplayed();
        } catch (Exception e) {
            estamosEnLaPantallaDeLogin = false;
        }
        Assertions.assertTrue(estamosEnLaPantallaDeLogin,
                "ERROR: la pantalla de login no se cargo correctamente");
    }

    @When("ingresa el email {string}")
    public void ingresaElEmail(String email){
        loginPage.enterEmail(email);
    }

    @And("ingresa el password {string}")
    public void ingresElPassword(String password){
        loginPage.enterPassword(password);
    }

    @And("hacer clic en el boton login")
    public void haceClicEnElBotonLogin(){
        try {
            driver.hideKeyboard();
        } catch (Exception tecladoNoVisible) {
        }
        loginPage.clickLoginButton();
    }

    @Then("deberia acceder a la pantalla principal")
    public void deberiaAccederALaPantallaPrincipal(){
        boolean accesoCorrectoAPantallaPrincipal = homePage.isHomePageDisplayed();
        Assertions.assertTrue(accesoCorrectoAPantallaPrincipal,
                "ERROR: el usuario no logro acceder a la pantalla principal tras un login con credenciales validas");
    }

    @Then("deberia ver un mensaje de error")
    public void deberiaVerUnMensajeDeError(){
        boolean mensajeDeErrorDeLoginFallidoVisible = false;
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement mensajeDeError = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[contains(@text,\"incorrect\") or contains(@text,\"no registrad\") or contains(@text,\"inválid\") or contains(@text,\"invalid\") or contains(@text,\"Error\") or contains(@text,\"error\")]")
            ));
            mensajeDeErrorDeLoginFallidoVisible = mensajeDeError.isDisplayed();
        } catch (Exception e) {
            mensajeDeErrorDeLoginFallidoVisible = false;
        }
        Assertions.assertTrue(mensajeDeErrorDeLoginFallidoVisible,
                "ERROR: no se visualizo el mensaje de error tras un intento de login con credenciales invalidas");
    }
}

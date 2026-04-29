package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProfilePage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LogoutSteps {

    private static AndroidDriver driver;
    private static LoginPage loginPage;
    private static HomePage homePage;
    private static ProfilePage profilePage;

    @Before("@logout")
    public void prepararEscenarioDeLogout(){
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        profilePage = new ProfilePage(driver);
    }

    @After("@logout")
    public void cerrarSesionAppium(){
        AppiumConfig.quitDriver();
    }

    @When("hace clic en el menu de usuario")
    public void haceClicEnElMenuDeUsuario(){
        homePage.clickProfileTab();
        boolean pantallaDePerfilCargada = profilePage.estaLaPantallaDePerfilVisible();
        Assertions.assertTrue(pantallaDePerfilCargada,
                "ERROR: no se accedio a la pantalla de perfil del usuario");
        boolean botonCerrarSesionVisible = profilePage.isLogoutButtonVisible();
        Assertions.assertTrue(botonCerrarSesionVisible,
                "ERROR: el boton de cerrar sesion no es visible en la pantalla de perfil");
    }

    @And("hace clic en cerrar sesion")
    public void haceClicEnCerrarSesion(){
        profilePage.clickLogout();
    }

    @Then("deberia regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin(){
        boolean elUsuarioYaNoEstaEnLaPantallaPrincipal = !homePage.isHomePageDisplayed();
        Assertions.assertTrue(elUsuarioYaNoEstaEnLaPantallaPrincipal,
                "ERROR: tras cerrar sesion el usuario sigue en la pantalla principal y no regreso a la pantalla de login");
    }
}

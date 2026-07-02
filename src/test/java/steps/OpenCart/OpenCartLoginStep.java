package steps.OpenCart;

import com.google.gson.JsonObject;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.OpenCart.Account.OpenCartAccountPage;
import pages.OpenCart.Home.OpenCartHomePage;
import pages.OpenCart.Login.OpenCartLoginPage;
import pages.OpenCart.Register.OpenCartRegisterPage;
import util.OpenCartDataReader;
import util.OpenCartTestContext;

import java.io.IOException;

public class OpenCartLoginStep {

    private final OpenCartHomePage homePage = new OpenCartHomePage();
    private final OpenCartLoginPage loginPage = new OpenCartLoginPage();
    private final OpenCartRegisterPage registerPage = new OpenCartRegisterPage();
    private final OpenCartAccountPage accountPage = new OpenCartAccountPage();

    @When("inicio sesion con usuario {string}")
    public void inicioSesionConUsuario(String perfilUsuario) throws IOException {
        homePage.irALogin();
        JsonObject user = OpenCartDataReader.getDataset(perfilUsuario);
        String email = user.get("email").getAsString();
        String password = user.get("password").getAsString();
        OpenCartTestContext.setRegisteredCredentials(email, password);
        loginPage.ingresarCredenciales(email, password);
        loginPage.validarLoginExitoso();
        homePage.irAPaginaInicio();
    }

    @When("ingreso a My Account para realizar login")
    public void ingresoAMyAccountParaRealizarLogin() {
        homePage.irALogin();
    }

    @When("ingreso a My Account para realizar register")
    public void ingresoAMyAccountParaRealizarRegister() {
        homePage.irARegister();
    }

    @And("ingreso datos de registro {string}")
    public void ingresoDatosDeRegistro(String perfilRegistro) throws IOException {
        JsonObject registroData = OpenCartDataReader.getDataset(perfilRegistro);
        String email = OpenCartDataReader.generarEmailUnico(perfilRegistro);
        String password = registroData.get("password").getAsString();

        OpenCartTestContext.setRegisteredCredentials(email, password);

        registerPage.completarFormularioRegistro(
                registroData.get("firstName").getAsString(),
                registroData.get("lastName").getAsString(),
                email,
                registroData.get("telephone").getAsString(),
                password
        );
    }

    @And("ingreso credenciales del usuario registrado")
    public void ingresoCredencialesDelUsuarioRegistrado() {
        loginPage.ingresarCredenciales(
                OpenCartTestContext.getRegisteredEmail(),
                OpenCartTestContext.getRegisteredPassword()
        );
    }

    @And("ingreso credenciales {string}")
    public void ingresoCredenciales(String perfilUsuario) throws IOException {
        JsonObject user = OpenCartDataReader.getDataset(perfilUsuario);
        String email = user.get("email").getAsString();
        String password = user.get("password").getAsString();

        OpenCartTestContext.setRegisteredCredentials(email, password);
        loginPage.ingresarCredenciales(email, password);
    }

    @And("selecciono aceptar politicas de privacidad")
    public void seleccionoAceptarPoliticasDePrivacidad() {
        registerPage.aceptarPoliticasPrivacidad();
    }

    @And("confirmo registro")
    public void confirmoRegistro() {
        registerPage.clickContinue();
    }

    @And("selecciono My Account y realizo logout")
    public void seleccionoMyAccountYRealizoLogout() {
        homePage.realizarLogout();
    }

    @Then("se valida que el login fue exitoso")
    public void seValidaQueElLoginFueExitoso() {
        loginPage.validarLoginExitoso();
    }

    @And("ingreso a editar mi cuenta")
    public void ingresoAEditarMiCuenta() {
        accountPage.irAEditarCuenta();
    }

    @And("valido que el email en mi cuenta coincide con el usuario logueado")
    public void validoQueElEmailEnMiCuentaCoincideConElUsuarioLogueado() {
        accountPage.validarEmailEnCuenta(OpenCartTestContext.getRegisteredEmail());
    }

    @And("se realiza logout")
    public void seRealizaLogout() {
        homePage.realizarLogout();
    }
}

package steps.OpenCart;

import constants.Constant;
import constants.Navegador;
import driverConfig.DriverContext;
import driverConfig.NavSelector;
import io.cucumber.java.en.Given;
import util.MetodosGenericos;

import java.net.MalformedURLException;

import static org.junit.Assert.assertTrue;

public class OpenCartBackgroundStep {

    @Given("estoy en la página de inicio de opencart")
    public void estoyEnLaPaginaDeInicioDeOpencart() throws MalformedURLException {
        String navegador = System.getProperty("nav", "default");
        Navegador nav = NavSelector.seleccionNavegador(navegador);
        DriverContext.setUp(nav, Constant.URL_OpenCart);
        MetodosGenericos.esperar(2);
        MetodosGenericos.esperarPaginaCargada();
        String urlValidar = DriverContext.getDriver().getCurrentUrl();
        assertTrue("No se cargo la pagina de OpenCart.", urlValidar.contains("opencart.abstracta.us"));
    }
}

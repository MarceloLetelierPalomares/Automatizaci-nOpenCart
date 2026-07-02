package pages.OpenCart.Login;

import driverConfig.DriverContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.MetodosGenericos;

import static org.junit.Assert.fail;

public class OpenCartLoginPage {

    private static final Logger log = LoggerFactory.getLogger(OpenCartLoginPage.class);
    private final WebDriver driver;
    private final OpenCartLoginLocators pageElements;

    public OpenCartLoginPage() {
        this.driver = DriverContext.getDriver();
        pageElements = PageFactory.initElements(driver, OpenCartLoginLocators.class);
    }

    public void ingresarCredenciales(String email, String password) {
        try {
            MetodosGenericos.esperarPaginaCargada();
            MetodosGenericos.sendKeys(pageElements.inputEmail, 30, email);
            MetodosGenericos.sendKeys(pageElements.inputPassword, 30, password);
            MetodosGenericos.click(pageElements.btnLogin, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al ingresar credenciales de login", e);
            fail("No se pudieron ingresar las credenciales de login.");
        }
    }

    public void validarLoginExitoso() {
        try {
            MetodosGenericos.esperarPaginaCargada();
            String urlActual = driver.getCurrentUrl();
            if (!urlActual.contains("route=account/account")) {
                fail("El login no fue exitoso. URL actual: " + urlActual);
            }
        } catch (Exception e) {
            log.error("Error al validar login exitoso", e);
            fail("No se pudo validar que el login fue exitoso.");
        }
    }
}

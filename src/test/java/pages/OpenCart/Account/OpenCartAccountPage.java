package pages.OpenCart.Account;

import driverConfig.DriverContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.MetodosGenericos;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class OpenCartAccountPage {

    private static final Logger log = LoggerFactory.getLogger(OpenCartAccountPage.class);
    private final WebDriver driver;
    private final OpenCartAccountLocators pageElements;

    public OpenCartAccountPage() {
        this.driver = DriverContext.getDriver();
        pageElements = PageFactory.initElements(driver, OpenCartAccountLocators.class);
    }

    public void irAEditarCuenta() {
        try {
            MetodosGenericos.esperarPaginaCargada();
            MetodosGenericos.click(pageElements.lnkEditAccount, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al ingresar a editar cuenta", e);
            fail("No se pudo ingresar a la pagina de editar cuenta.");
        }
    }

    public void validarEmailEnCuenta(String emailEsperado) {
        try {
            MetodosGenericos.visualizarObjeto(pageElements.inputEmail, 30);
            String emailActual = MetodosGenericos.accionGetAtributo(
                    pageElements.inputEmail, "value", "input-email");
            assertEquals(
                    "El email en la cuenta no coincide con el del login.",
                    emailEsperado,
                    emailActual
            );
        } catch (Exception e) {
            log.error("Error al validar email en cuenta", e);
            fail("No se pudo validar el email en la pagina de editar cuenta.");
        }
    }
}

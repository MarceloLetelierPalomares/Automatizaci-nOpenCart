package pages.OpenCart.Register;

import driverConfig.DriverContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.MetodosGenericos;

import static org.junit.Assert.fail;

public class OpenCartRegisterPage {

    private static final Logger log = LoggerFactory.getLogger(OpenCartRegisterPage.class);
    private final WebDriver driver;
    private final OpenCartRegisterLocators pageElements;

    public OpenCartRegisterPage() {
        this.driver = DriverContext.getDriver();
        pageElements = PageFactory.initElements(driver, OpenCartRegisterLocators.class);
    }

    public void completarFormularioRegistro(String firstName, String lastName, String email,
                                            String telephone, String password) {
        try {
            MetodosGenericos.esperarPaginaCargada();
            MetodosGenericos.sendKeys(pageElements.inputFirstName, 30, firstName);
            MetodosGenericos.sendKeys(pageElements.inputLastName, 30, lastName);
            MetodosGenericos.sendKeys(pageElements.inputEmail, 30, email);
            MetodosGenericos.sendKeys(pageElements.inputTelephone, 30, telephone);
            MetodosGenericos.sendKeys(pageElements.inputPassword, 30, password);
            MetodosGenericos.sendKeys(pageElements.inputConfirmPassword, 30, password);
        } catch (Exception e) {
            log.error("Error al completar formulario de registro", e);
            fail("No se pudo completar el formulario de registro.");
        }
    }

    public void aceptarPoliticasPrivacidad() {
        try {
            if (!pageElements.chkPrivacyPolicy.isSelected()) {
                MetodosGenericos.click(pageElements.chkPrivacyPolicy, 30);
            }
        } catch (Exception e) {
            log.error("Error al aceptar politicas de privacidad", e);
            fail("No se pudo aceptar las politicas de privacidad.");
        }
    }

    public void clickContinue() {
        try {
            MetodosGenericos.click(pageElements.btnContinue, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al hacer clic en Continue del registro", e);
            fail("No se pudo hacer clic en Continue del registro.");
        }
    }
}

package util;

import driverConfig.DriverContext;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

import static org.junit.Assert.fail;

public class MetodosGenericos {

    private static final Logger log = LoggerFactory.getLogger(MetodosGenericos.class);

    private MetodosGenericos() {
    }

    public static void click(WebElement element, int timeout) {
        try {
            if (visualizarObjeto(element, timeout)) {
                WebDriverWait wait = new WebDriverWait(DriverContext.getDriver(), Duration.ofSeconds(timeout));
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
            } else {
                Assertions.fail("fallo la interacción con el elemento: " + element);
            }
        } catch (AssertionError e) {
            throw e;
        } catch (org.openqa.selenium.UnhandledAlertException e) {
            throw new AssertionError("Apareció una alerta inesperada al intentar hacer clic en el elemento: " + element, e);
        } catch (Exception e) {
            throw new AssertionError("Error al hacer clic en el elemento: " + element, e);
        }
    }

    public static void sendKeys(WebElement element, int timeout, String texto) {
        try {
            if (visualizarObjeto(element, timeout)) {
                WebDriverWait wait = new WebDriverWait(DriverContext.getDriver(), Duration.ofSeconds(timeout));
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.sendKeys(texto);
            } else {
                Assertions.fail("fallo la escritura en el elemento: " + element);
            }
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new AssertionError("Error al escribir '" + texto + "' en el elemento: " + element, e);
        }
    }

    public static void redireccionUrl(String url) {
        DriverContext.getDriver().navigate().to(url);
        esperarPaginaCargada();
    }

    public static boolean seleccionarPorTexto(WebElement locator, String textoVisible) {
        WebDriverWait wait = new WebDriverWait(DriverContext.getDriver(), Duration.ofSeconds(30));
        try {
            wait.until(ExpectedConditions.visibilityOf(locator));
            WebElement combo = wait.until(ExpectedConditions.elementToBeClickable(locator));
            Select select = new Select(combo);
            select.selectByVisibleText(textoVisible);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Fallo al seleccionar el valor '" + textoVisible + "' en el combo: " + e.getMessage(), e);
        }
    }

    public static void mouseHoverElement(WebElement element) {
        Actions act = new Actions(DriverContext.getDriver());
        act.moveToElement(element).perform();
    }

    public static boolean visualizarObjeto(WebElement elementName, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverContext.getDriver(), Duration.ofSeconds(timeout));
            wait.until(ExpectedConditions.visibilityOf(elementName));
            return true;
        } catch (Exception e) {
            log.debug("Elemento no visible: {}", elementName);
            return false;
        }
    }

    public static boolean visualizarObjeto(By locator, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverContext.getDriver(), Duration.ofSeconds(timeout));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public static void esperar(int tiempo) {
        try {
            log.debug("Esperando: {}s", tiempo);
            Thread.sleep(tiempo * 1000L);
        } catch (InterruptedException io) {
            Thread.currentThread().interrupt();
            log.warn("Interrupción durante espera: {}", io.getMessage());
        }
    }

    public static WebElement crearElemento(By localizador) {
        return DriverContext.getDriver().findElement(localizador);
    }

    public static void accionClicJS(WebElement element) {
        try {
            JavascriptExecutor executor = (JavascriptExecutor) DriverContext.getDriver();
            executor.executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            fail("No se pudo hacer clic con JS en el elemento");
        }
    }

    public static String accionGetText(WebElement element) {
        try {
            return element.getText();
        } catch (Exception e) {
            return null;
        }
    }

    public static String accionGetAtributo(WebElement element, String atributo, String nombreElemento) {
        try {
            return element.getAttribute(atributo);
        } catch (Exception e) {
            fail("No se pudo obtener el atributo '" + atributo + "' de " + nombreElemento);
            return null;
        }
    }

    public static void scrollElement(WebElement element) {
        Actions actions = new Actions(DriverContext.getDriver());
        actions.moveToElement(element).perform();
    }

    public static void esperarPaginaCargada() {
        ExpectedCondition<Boolean> expectation = driver ->
                ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete");
        try {
            esperar(1);
            WebDriverWait wait = new WebDriverWait(DriverContext.getDriver(), Duration.ofSeconds(120));
            wait.until(expectation);
        } catch (Exception e) {
            fail("La página no se cargó en 120 segundos: " + e.getMessage());
        }
    }
}

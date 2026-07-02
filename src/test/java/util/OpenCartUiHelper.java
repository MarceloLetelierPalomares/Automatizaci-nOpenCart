package util;

import driverConfig.DriverContext;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class OpenCartUiHelper {

    private static final By BTN_BITNAMI_CLOSE = By.xpath("//*[@id='bitnami-close-banner-button']");

    private OpenCartUiHelper() {
    }

    public static void cerrarBannerBitnamiSiVisible() {
        if (MetodosGenericos.visualizarObjeto(BTN_BITNAMI_CLOSE, 2)) {
            WebElement btnCerrar = MetodosGenericos.crearElemento(BTN_BITNAMI_CLOSE);
            MetodosGenericos.click(btnCerrar, 10);
            MetodosGenericos.esperar(1);
        }
    }

    public static void ocultarOverlayBitnami() {
        cerrarBannerBitnamiSiVisible();
        try {
            JavascriptExecutor js = (JavascriptExecutor) DriverContext.getDriver();
            js.executeScript(
                    "document.querySelectorAll(" +
                            "'#bitnami-close-banner-button, img.bitnami-corner-image, .bitnami-corner-image, a[href*=\"bitnami\"]'" +
                            ").forEach(function(el) {" +
                            "  if (el) { el.style.display = 'none'; el.style.visibility = 'hidden'; el.style.pointerEvents = 'none'; }" +
                            "});"
            );
        } catch (Exception ignored) {
            // No bloquear el flujo si el overlay no existe
        }
    }

    public static void clickConCierreBannerBitnami(WebElement element, int timeout) {
        ocultarOverlayBitnami();
        MetodosGenericos.scrollElement(element);
        ocultarOverlayBitnami();

        try {
            if (esClickeable(element, 5)) {
                MetodosGenericos.click(element, timeout);
            } else {
                ocultarOverlayBitnami();
                MetodosGenericos.accionClicJS(element);
            }
        } catch (AssertionError e) {
            ocultarOverlayBitnami();
            MetodosGenericos.accionClicJS(element);
        }
    }

    public static void clickContinueConBanner(WebElement element, int timeout) {
        clickConCierreBannerBitnami(element, timeout);
    }

    private static boolean esClickeable(WebElement element, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverContext.getDriver(), Duration.ofSeconds(timeout));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}

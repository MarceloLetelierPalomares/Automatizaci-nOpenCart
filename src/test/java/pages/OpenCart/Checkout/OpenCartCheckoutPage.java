package pages.OpenCart.Checkout;

import driverConfig.DriverContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.MetodosGenericos;
import util.OpenCartUiHelper;

import java.util.List;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class OpenCartCheckoutPage {

    private static final Logger log = LoggerFactory.getLogger(OpenCartCheckoutPage.class);
    private static final By BTN_CONTINUE = By.xpath("//input[@value='Continue']");
    private static final By TXT_COMMENT = By.xpath("//textarea[@name='comment']");
    private static final By CHK_TERMS = By.xpath("//input[@name='agree']");
    private static final By CHK_TERMS_CONFIRM = By.xpath(
            "//*[@id='collapse-checkout-confirm']//input[@type='checkbox' and @name='agree']");
    private static final By BTN_CONFIRM_ORDER = By.xpath("//input[@id='button-confirm']");
    private static final By LBL_ORDER_SUCCESS = By.xpath("//h1[contains(text(),'Your order has been placed')]");

    private static final By PANEL_BILLING = By.id("collapse-payment-address");
    private static final By PANEL_SHIPPING = By.id("collapse-shipping-address");
    private static final By PANEL_SHIPPING_METHOD = By.id("collapse-shipping-method");
    private static final By PANEL_PAYMENT_METHOD = By.id("collapse-payment-method");
    private static final By PANEL_CONFIRM = By.id("collapse-checkout-confirm");

    private static final By BTN_BILLING_CONTINUE = By.id("button-payment-address");
    private static final By BTN_SHIPPING_CONTINUE = By.id("button-shipping-address");
    private static final By BTN_SHIPPING_METHOD_CONTINUE = By.id("button-shipping-method");
    private static final By BTN_PAYMENT_METHOD_CONTINUE = By.id("button-payment-method");

    private static final int MAX_PASOS_CHECKOUT = 6;

    private OpenCartCheckoutLocators pageElements;

    public OpenCartCheckoutPage() {
    }

    private WebDriver driver() {
        return DriverContext.getDriver();
    }

    private void reinicializarLocators() {
        pageElements = PageFactory.initElements(driver(), OpenCartCheckoutLocators.class);
    }

    public void seleccionarGuestCheckout() {
        try {
            reinicializarLocators();
            MetodosGenericos.esperarPaginaCargada();
            OpenCartUiHelper.clickConCierreBannerBitnami(pageElements.rdoGuestCheckout, 30);
        } catch (Exception e) {
            log.error("Error al seleccionar guest checkout", e);
            fail("No se pudo seleccionar guest checkout.");
        }
    }

    public void clickContinueVisible() {
        try {
            clickContinueEnPasoActivoDelAcordeon();
        } catch (Exception e) {
            log.error("Error al hacer clic en Continue", e);
            fail("No se pudo hacer clic en Continue.");
        }
    }

    private boolean isPanelExpanded(By panelLocator) {
        try {
            WebElement panel = driver().findElement(panelLocator);
            if (!panel.isDisplayed() || panel.getSize().getHeight() <= 0) {
                return false;
            }
            String panelClass = panel.getAttribute("class");
            if (panelClass == null) {
                return false;
            }
            return panelClass.matches(".*\\bin\\b.*") || panelClass.matches(".*\\bshow\\b.*");
        } catch (Exception e) {
            return false;
        }
    }

    private boolean estaEnPaymentMethod() {
        return MetodosGenericos.visualizarObjeto(TXT_COMMENT, 3);
    }

    private boolean estaEnConfirmOrder() {
        return isPanelExpanded(PANEL_CONFIRM) || MetodosGenericos.visualizarObjeto(CHK_TERMS, 3);
    }

    private void seleccionarPrimerMetodoPagoSiVisible() {
        if (!isPanelExpanded(PANEL_PAYMENT_METHOD)) {
            return;
        }
        try {
            List<WebElement> radios = driver().findElements(
                    By.xpath("//*[@id='collapse-payment-method']//input[@type='radio' and @name='payment_method']"));
            for (WebElement radio : radios) {
                if (radio.isDisplayed() && radio.isEnabled() && !radio.isSelected()) {
                    OpenCartUiHelper.clickConCierreBannerBitnami(radio, 30);
                    MetodosGenericos.esperar(1);
                    return;
                }
            }
        } catch (Exception e) {
            log.warn("No se pudo seleccionar metodo de pago: {}", e.getMessage());
        }
    }

    private void continuarDesdePaymentMethod() {
        seleccionarPrimerMetodoPagoSiVisible();
        if (existeBotonVisible(BTN_PAYMENT_METHOD_CONTINUE)) {
            clickContinueEnPanel(BTN_PAYMENT_METHOD_CONTINUE, "Payment Method");
            return;
        }
        clickContinueEnPasoActivoDelAcordeon();
    }

    private void seleccionarPrimerMetodoEnvioSiVisible() {
        if (!isPanelExpanded(PANEL_SHIPPING_METHOD)) {
            return;
        }
        try {
            List<WebElement> radios = driver().findElements(
                    By.xpath("//*[@id='collapse-shipping-method']//input[@type='radio' and @name='shipping_method']"));
            for (WebElement radio : radios) {
                if (radio.isDisplayed() && radio.isEnabled() && !radio.isSelected()) {
                    OpenCartUiHelper.clickConCierreBannerBitnami(radio, 30);
                    MetodosGenericos.esperar(1);
                    return;
                }
            }
        } catch (Exception e) {
            log.warn("No se pudo seleccionar metodo de envio: {}", e.getMessage());
        }
    }

    private void clickContinueEnPanel(By btnContinue, String nombrePaso) {
        OpenCartUiHelper.ocultarOverlayBitnami();
        WebElement btn = MetodosGenericos.crearElemento(btnContinue);
        MetodosGenericos.visualizarObjeto(btn, 30);
        log.info("Checkout: continuando en paso {}", nombrePaso);
        OpenCartUiHelper.clickConCierreBannerBitnami(btn, 30);
        MetodosGenericos.esperar(3);
    }

    private void clickContinueEnPasoActivoDelAcordeon() {
        OpenCartUiHelper.ocultarOverlayBitnami();
        seleccionarPrimerMetodoEnvioSiVisible();

        if (isPanelExpanded(PANEL_BILLING) && existeBotonVisible(BTN_BILLING_CONTINUE)) {
            clickContinueEnPanel(BTN_BILLING_CONTINUE, "Billing Details");
            return;
        }
        if (isPanelExpanded(PANEL_SHIPPING) && existeBotonVisible(BTN_SHIPPING_CONTINUE)) {
            clickContinueEnPanel(BTN_SHIPPING_CONTINUE, "Delivery Details");
            return;
        }
        if (isPanelExpanded(PANEL_SHIPPING_METHOD) && existeBotonVisible(BTN_SHIPPING_METHOD_CONTINUE)) {
            clickContinueEnPanel(BTN_SHIPPING_METHOD_CONTINUE, "Delivery Method");
            return;
        }

        List<WebElement> botonesContinue = driver().findElements(
                By.xpath("//div[contains(@class,'panel-collapse')]"
                        + "[contains(concat(' ', normalize-space(@class), ' '), ' in ')"
                        + " or contains(concat(' ', normalize-space(@class), ' '), ' show ')]"
                        + "//input[@value='Continue']"));
        for (WebElement boton : botonesContinue) {
            if (boton.isDisplayed() && boton.isEnabled()) {
                log.info("Checkout: continuando con boton Continue del panel activo (fallback)");
                OpenCartUiHelper.clickConCierreBannerBitnami(boton, 30);
                MetodosGenericos.esperar(3);
                return;
            }
        }
        fail("No se encontro un boton Continue visible en el paso activo del checkout.");
    }

    private boolean existeBotonVisible(By btnContinue) {
        try {
            WebElement btn = driver().findElement(btnContinue);
            return btn.isDisplayed() && btn.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public void completarFormularioPago(String firstName, String lastName, String email, String telephone,
                                        String company, String address, String city, String postCode,
                                        String country, String region) {
        try {
            reinicializarLocators();
            MetodosGenericos.esperarPaginaCargada();
            MetodosGenericos.sendKeys(pageElements.inputPaymentFirstName, 30, firstName);
            MetodosGenericos.sendKeys(pageElements.inputPaymentLastName, 30, lastName);
            MetodosGenericos.sendKeys(pageElements.inputPaymentEmail, 30, email);
            MetodosGenericos.sendKeys(pageElements.inputPaymentTelephone, 30, telephone);
            if (company != null && !company.isBlank()) {
                MetodosGenericos.sendKeys(pageElements.inputPaymentCompany, 30, company);
            }
            MetodosGenericos.sendKeys(pageElements.inputPaymentAddress, 30, address);
            MetodosGenericos.sendKeys(pageElements.inputPaymentCity, 30, city);
            MetodosGenericos.sendKeys(pageElements.inputPaymentPostCode, 30, postCode);
            MetodosGenericos.seleccionarPorTexto(pageElements.ddlPaymentCountry, country);
            MetodosGenericos.esperar(2);
            MetodosGenericos.seleccionarPorTexto(pageElements.ddlPaymentZone, region);
        } catch (Exception e) {
            log.error("Error al completar formulario de pago", e);
            fail("No se pudo completar el formulario de pago.");
        }
    }

    public void agregarComentario(String comentario) {
        try {
            WebElement txtComment = MetodosGenericos.crearElemento(TXT_COMMENT);
            MetodosGenericos.sendKeys(txtComment, 30, comentario);
        } catch (Exception e) {
            log.error("Error al agregar comentario", e);
            fail("No se pudo agregar el comentario.");
        }
    }

    public void aceptarTerminos() {
        try {
            OpenCartUiHelper.ocultarOverlayBitnami();
            WebElement chkTerms = obtenerCheckboxTerminosVisible();
            MetodosGenericos.visualizarObjeto(chkTerms, 30);
            if (!chkTerms.isSelected()) {
                OpenCartUiHelper.clickConCierreBannerBitnami(chkTerms, 30);
            }
            if (!chkTerms.isSelected()) {
                MetodosGenericos.accionClicJS(chkTerms);
            }
            assertTrue("El checkbox de terminos y condiciones no quedo seleccionado.",
                    chkTerms.isSelected());
            log.info("Checkout: terminos y condiciones aceptados");
        } catch (Exception e) {
            log.error("Error al aceptar terminos", e);
            fail("No se pudo aceptar los terminos y condiciones.");
        }
    }

    private WebElement obtenerCheckboxTerminosVisible() {
        List<WebElement> checkboxes = driver().findElements(CHK_TERMS);
        for (WebElement checkbox : checkboxes) {
            if (checkbox.isDisplayed() && checkbox.isEnabled()) {
                return checkbox;
            }
        }
        if (MetodosGenericos.visualizarObjeto(CHK_TERMS_CONFIRM, 5)) {
            return MetodosGenericos.crearElemento(CHK_TERMS_CONFIRM);
        }
        return MetodosGenericos.crearElemento(CHK_TERMS);
    }

    private void continuarConfirmOrderConTerminos() {
        aceptarTerminos();
        clickContinueVisible();
    }

    public void continuarDespuesDeComentarioYAceptarTerminos() {
        try {
            clickContinueVisible();
            aceptarTerminos();
            clickContinueVisible();
        } catch (Exception e) {
            log.error("Error al continuar despues del comentario y aceptar terminos", e);
            fail("No se pudo continuar el checkout despues del comentario.");
        }
    }

    public void continuarCheckoutUsuarioLogeado() {
        try {
            MetodosGenericos.esperarPaginaCargada();
            OpenCartUiHelper.ocultarOverlayBitnami();

            for (int paso = 0; paso < MAX_PASOS_CHECKOUT && !estaEnPaymentMethod(); paso++) {
                if (isPanelExpanded(PANEL_BILLING)) {
                    log.info("Checkout logeado: paso activo Billing Details");
                } else if (isPanelExpanded(PANEL_SHIPPING)) {
                    log.info("Checkout logeado: paso activo Delivery Details");
                } else if (isPanelExpanded(PANEL_SHIPPING_METHOD)) {
                    log.info("Checkout logeado: paso activo Delivery Method");
                } else if (isPanelExpanded(PANEL_PAYMENT_METHOD)) {
                    log.info("Checkout logeado: paso activo Payment Method (esperando textarea comment)");
                } else {
                    log.info("Checkout logeado: detectando paso activo del acordeon");
                }
                clickContinueEnPasoActivoDelAcordeon();
            }

            assertTrue("No se llego al paso Payment Method en checkout logeado.", estaEnPaymentMethod());
            log.info("Checkout logeado: Payment Method visible y listo para completar");
        } catch (Exception e) {
            log.error("Error al continuar checkout de usuario logeado", e);
            fail("No se pudo continuar el checkout con usuario logeado.");
        }
    }

    public void completarCheckoutLogeado() {
        try {
            continuarCheckoutUsuarioLogeado();
            completarPaymentMethodLogeado();
        } catch (Exception e) {
            log.error("Error al completar checkout logeado", e);
            fail("No se pudo completar el checkout logeado.");
        }
    }

    private void completarPaymentMethodLogeado() {
        try {
            MetodosGenericos.esperarPaginaCargada();
            assertTrue("El paso Payment Method no esta visible.", estaEnPaymentMethod());

            seleccionarPrimerMetodoPagoSiVisible();
            continuarDesdePaymentMethod();

            MetodosGenericos.esperar(2);
            continuarConfirmOrderConTerminos();

            MetodosGenericos.esperar(2);
            assertTrue("El paso Confirm Order no esta visible despues de aceptar terminos.",
                    estaEnConfirmOrder());
            log.info("Checkout logeado: Confirm Order visible, listo para confirmar");
        } catch (Exception e) {
            log.error("Error al completar payment method logeado", e);
            fail("No se pudo completar el payment method del checkout logeado.");
        }
    }

    public void confirmarOrden() {
        try {
            MetodosGenericos.esperarPaginaCargada();
            OpenCartUiHelper.ocultarOverlayBitnami();

            if (MetodosGenericos.visualizarObjeto(CHK_TERMS, 3)) {
                aceptarTerminos();
            }

            WebElement btnConfirmOrder = MetodosGenericos.crearElemento(BTN_CONFIRM_ORDER);
            MetodosGenericos.visualizarObjeto(btnConfirmOrder, 30);
            OpenCartUiHelper.clickConCierreBannerBitnami(btnConfirmOrder, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al confirmar orden", e);
            fail("No se pudo confirmar la orden.");
        }
    }

    public void validarOrdenConfirmadaExitosa() {
        try {
            MetodosGenericos.esperarPaginaCargada();
            WebElement lblOrderSuccess = MetodosGenericos.crearElemento(LBL_ORDER_SUCCESS);
            assertTrue("No se visualizo el mensaje de orden confirmada.",
                    MetodosGenericos.visualizarObjeto(lblOrderSuccess, 30));
        } catch (Exception e) {
            log.error("Error al validar orden confirmada", e);
            fail("No se pudo validar la confirmacion de la orden.");
        }
    }
}

package pages.OpenCart.Cart;

import driverConfig.DriverContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.MetodosGenericos;
import util.OpenCartUiHelper;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class OpenCartCartPage {

    private static final Logger log = LoggerFactory.getLogger(OpenCartCartPage.class);
    private static final By BTN_CHECKOUT = By.xpath(
            "//a[contains(@href,'checkout/checkout') and contains(@class,'btn-primary')]");

    private final WebDriver driver;
    private final OpenCartCartLocators pageElements;

    public OpenCartCartPage() {
        this.driver = DriverContext.getDriver();
        pageElements = PageFactory.initElements(driver, OpenCartCartLocators.class);
    }

    public void agregarAlCarrito() {
        try {
            MetodosGenericos.click(pageElements.btnAddToCart, 30);
            MetodosGenericos.esperar(2);
        } catch (Exception e) {
            log.error("Error al agregar producto al carrito", e);
            fail("No se pudo agregar el producto al carrito.");
        }
    }

    public void agregarAlCarritoConCantidad(int cantidad) {
        try {
            if (cantidad < 1) {
                fail("La cantidad debe ser mayor o igual a 1.");
            }
            if (MetodosGenericos.visualizarObjeto(pageElements.inputQuantity, 5)) {
                pageElements.inputQuantity.clear();
                MetodosGenericos.sendKeys(pageElements.inputQuantity, 10, String.valueOf(cantidad));
                agregarAlCarrito();
                validarAlertaExito();
                return;
            }
            for (int i = 0; i < cantidad; i++) {
                agregarAlCarrito();
                validarAlertaExito();
            }
        } catch (Exception e) {
            log.error("Error al agregar producto al carrito con cantidad {}", cantidad, e);
            fail("No se pudo agregar la cantidad indicada al carrito.");
        }
    }

    public void validarAlertaExito() {
        try {
            assertTrue("No se visualizo la alerta de exito al agregar al carrito.",
                    MetodosGenericos.visualizarObjeto(pageElements.divAlertSuccess, 15));
        } catch (Exception e) {
            log.error("Error al validar alerta de exito", e);
            fail("No se pudo validar la alerta de exito.");
        }
    }

    public void irAViewCart() {
        try {
            MetodosGenericos.click(pageElements.lnkShoppingCart, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al ir a View Cart", e);
            fail("No se pudo navegar a View Cart.");
        }
    }

    public void validarProductoEnLista(String nombreProducto) {
        try {
            By xpathProducto = By.xpath(
                    "//table[contains(@class,'table-bordered')]//a[normalize-space()='" + nombreProducto + "']");
            WebElement producto = MetodosGenericos.crearElemento(xpathProducto);
            assertTrue("El producto no se encuentra en la lista del carrito.",
                    MetodosGenericos.visualizarObjeto(producto, 30));
        } catch (Exception e) {
            log.error("Error al validar producto en carrito", e);
            fail("No se pudo validar el producto en la lista del carrito.");
        }
    }

    public void validarTotalCoincideConPrecioCapturado(String nombreProducto, String precioUnitario, int cantidad) {
        try {
            By xpathTotal = By.xpath(
                    "//form//table[contains(@class,'table-bordered')]//tr[td//a[contains(.,'"
                            + nombreProducto + "')]]/td[last()]");
            WebElement totalElement = MetodosGenericos.crearElemento(xpathTotal);
            MetodosGenericos.visualizarObjeto(totalElement, 30);
            String totalCarrito = MetodosGenericos.accionGetText(totalElement).trim();

            double unitario = Double.parseDouble(normalizarPrecio(precioUnitario));
            double totalEsperado = unitario * cantidad;

            assertEquals(
                    "El total en carrito no coincide con el precio unitario por la cantidad indicada.",
                    String.format("%.2f", totalEsperado),
                    String.format("%.2f", Double.parseDouble(normalizarPrecio(totalCarrito)))
            );
        } catch (Exception e) {
            log.error("Error al validar total en carrito", e);
            fail("No se pudo validar el total del producto en el carrito.");
        }
    }

    private String normalizarPrecio(String precio) {
        return precio.replaceAll("[^0-9.]", "");
    }

    public void clickCheckout() {
        try {
            WebElement btnCheckout = MetodosGenericos.crearElemento(BTN_CHECKOUT);
            OpenCartUiHelper.clickConCierreBannerBitnami(btnCheckout, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al hacer clic en Checkout", e);
            fail("No se pudo hacer clic en Checkout.");
        }
    }
}

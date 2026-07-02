package pages.OpenCart.WishList;

import driverConfig.DriverContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.MetodosGenericos;
import util.OpenCartUiHelper;

import java.util.List;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class OpenCartWishListPage {

    private static final Logger log = LoggerFactory.getLogger(OpenCartWishListPage.class);
    private static final By BTN_ADD_TO_WISHLIST = By.xpath("//button[contains(@data-original-title,'Wish List')][1]");
    private static final By SPN_WISHLIST_TOTAL = By.xpath("//*[@id='wishlist-total']/span");

    private static final By BTN_ADD_TO_CART = By.xpath("//button[contains(@onclick,'cart.add')]");
    private static final By BTN_REMOVE = By.xpath("//a[contains(@data-original-title,'Remove')]");

    public OpenCartWishListPage() {
    }

    private WebDriver driver() {
        return DriverContext.getDriver();
    }

    public void agregarProductoActualAWishList() {
        try {
            MetodosGenericos.esperarPaginaCargada();
            WebElement btnWishList = MetodosGenericos.crearElemento(BTN_ADD_TO_WISHLIST);
            OpenCartUiHelper.clickConCierreBannerBitnami(btnWishList, 30);
            MetodosGenericos.esperar(2);
        } catch (Exception e) {
            log.error("Error al agregar producto a wish list", e);
            fail("No se pudo agregar el producto a la wish list.");
        }
    }

    public void abrirWishList() {
        try {
            WebElement spnWishListTotal = MetodosGenericos.crearElemento(SPN_WISHLIST_TOTAL);
            OpenCartUiHelper.clickConCierreBannerBitnami(spnWishListTotal, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al abrir wish list", e);
            fail("No se pudo abrir la wish list.");
        }
    }

    public void validarProductosEnWishList(List<String> productos) {
        try {
            for (String producto : productos) {
                By xpathProducto = By.xpath(
                        "//table[contains(@class,'table-hover')]//a[normalize-space()='" + producto + "']");
                WebElement elemento = MetodosGenericos.crearElemento(xpathProducto);
                assertTrue("El producto no aparece en la wish list: " + producto,
                        MetodosGenericos.visualizarObjeto(elemento, 30));
            }
        } catch (Exception e) {
            log.error("Error al validar productos en wish list", e);
            fail("No se pudieron validar los productos en la wish list.");
        }
    }

    public void agregarProductosDeWishListAlCarrito() {
        try {
            List<WebElement> botonesAgregar = driver().findElements(BTN_ADD_TO_CART);
            if (botonesAgregar.isEmpty()) {
                fail("No se encontraron botones para agregar productos al carrito desde wish list.");
            }
            for (WebElement boton : botonesAgregar) {
                if (boton.isDisplayed() && boton.isEnabled()) {
                    OpenCartUiHelper.clickConCierreBannerBitnami(boton, 30);
                    MetodosGenericos.esperar(1);
                }
            }
        } catch (Exception e) {
            log.error("Error al agregar productos de wish list al carrito", e);
            fail("No se pudieron agregar los productos de wish list al carrito.");
        }
    }

    public void eliminarProductosDeWishList() {
        try {
            List<WebElement> botonesEliminar = driver().findElements(BTN_REMOVE);
            while (!botonesEliminar.isEmpty()) {
                WebElement boton = botonesEliminar.get(0);
                if (boton.isDisplayed() && boton.isEnabled()) {
                    OpenCartUiHelper.clickConCierreBannerBitnami(boton, 30);
                    MetodosGenericos.esperar(1);
                }
                botonesEliminar = driver().findElements(BTN_REMOVE);
            }
        } catch (Exception e) {
            log.error("Error al eliminar productos de wish list", e);
            fail("No se pudieron eliminar los productos de la wish list.");
        }
    }
}

package pages.OpenCart.Home;

import constants.Constant;
import driverConfig.DriverContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.MetodosGenericos;
import util.OpenCartUiHelper;

import static org.junit.Assert.fail;

public class OpenCartHomePage {

    private static final Logger log = LoggerFactory.getLogger(OpenCartHomePage.class);
    private static final By INPUT_SEARCH = By.xpath("//input[@placeholder='Search']");
    private static final By BTN_SEARCH = By.xpath("//i[@class='fa fa-search']");
    private static final By SPN_SHOPPING_CART = By.xpath("//a[@title='Shopping Cart']/span");

    private final WebDriver driver;
    private OpenCartHomeLocators pageElements;

    public OpenCartHomePage() {
        this.driver = DriverContext.getDriver();
        reinicializarLocators();
    }

    private void reinicializarLocators() {
        pageElements = PageFactory.initElements(driver, OpenCartHomeLocators.class);
    }

    public void irAPaginaInicio() {
        try {
            MetodosGenericos.redireccionUrl(Constant.URL_OpenCart);
            MetodosGenericos.esperarPaginaCargada();
            reinicializarLocators();
        } catch (Exception e) {
            log.error("Error al volver a la pagina de inicio", e);
            fail("No se pudo volver a la pagina de inicio de OpenCart.");
        }
    }

    public void abrirMenuMyAccount() {
        try {
            MetodosGenericos.esperarPaginaCargada();
            MetodosGenericos.mouseHoverElement(pageElements.spnMyAccount);
            MetodosGenericos.click(pageElements.spnMyAccount, 30);
        } catch (Exception e) {
            log.error("Error al abrir el menu My Account", e);
            fail("No se pudo abrir el menu My Account.");
        }
    }

    public void irALogin() {
        try {
            abrirMenuMyAccount();
            MetodosGenericos.click(pageElements.lnkLogin, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al navegar a Login", e);
            fail("No se pudo navegar a la pagina de Login.");
        }
    }

    public void irARegister() {
        try {
            abrirMenuMyAccount();
            MetodosGenericos.click(pageElements.lnkRegister, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al navegar a Register", e);
            fail("No se pudo navegar a la pagina de Register.");
        }
    }

    public void buscarYSeleccionarProducto(String nombreProducto) {
        try {
            irAPaginaInicio();
            OpenCartUiHelper.ocultarOverlayBitnami();
            seleccionarRecuadroSearch();
            ingresarTextoBusqueda(nombreProducto);
            clickBotonBuscar();
            seleccionarPrimerItemFiltrado(nombreProducto);
        } catch (Exception e) {
            log.error("Error al buscar y seleccionar producto {}", nombreProducto, e);
            fail("No se pudo buscar y seleccionar el producto: " + nombreProducto);
        }
    }

    public void seleccionarRecuadroSearch() {
        try {
            WebElement inputSearch = MetodosGenericos.crearElemento(INPUT_SEARCH);
            MetodosGenericos.click(inputSearch, 30);
        } catch (Exception e) {
            log.error("Error al seleccionar recuadro search", e);
            fail("No se pudo seleccionar el recuadro de busqueda.");
        }
    }

    public void ingresarTextoBusqueda(String termino) {
        try {
            WebElement inputSearch = MetodosGenericos.crearElemento(INPUT_SEARCH);
            MetodosGenericos.visualizarObjeto(inputSearch, 30);
            inputSearch.clear();
            MetodosGenericos.click(inputSearch, 30);
            MetodosGenericos.sendKeys(inputSearch, 30, termino);
        } catch (Exception e) {
            log.error("Error al ingresar texto de busqueda", e);
            fail("No se pudo ingresar el termino de busqueda.");
        }
    }

    public void clickBotonBuscar() {
        try {
            WebElement btnSearch = MetodosGenericos.crearElemento(BTN_SEARCH);
            MetodosGenericos.click(btnSearch, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al hacer clic en buscar", e);
            fail("No se pudo hacer clic en el boton de busqueda.");
        }
    }

    public void seleccionarPrimerItemFiltrado(String nombreProducto) {
        try {
            MetodosGenericos.esperarPaginaCargada();
            By xpathProducto = By.xpath(
                    "//div[contains(@class,'product-layout')]//a[normalize-space()='" + nombreProducto + "']");
            WebElement lnkProducto = MetodosGenericos.crearElemento(xpathProducto);
            MetodosGenericos.visualizarObjeto(lnkProducto, 30);
            MetodosGenericos.click(lnkProducto, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al seleccionar producto {}", nombreProducto, e);
            fail("No se pudo seleccionar el producto: " + nombreProducto);
        }
    }

    public void abrirDropdownCarrito() {
        try {
            MetodosGenericos.click(pageElements.spnCartTotal, 30);
        } catch (Exception e) {
            log.error("Error al abrir dropdown del carrito", e);
            fail("No se pudo abrir el dropdown del carrito.");
        }
    }

    public void irAShoppingCart() {
        try {
            WebElement spnShoppingCart = MetodosGenericos.crearElemento(SPN_SHOPPING_CART);
            OpenCartUiHelper.clickConCierreBannerBitnami(spnShoppingCart, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al ir al shopping cart", e);
            fail("No se pudo ir al shopping cart.");
        }
    }

    public void realizarLogout() {
        try {
            abrirMenuMyAccount();
            MetodosGenericos.click(pageElements.lnkLogout, 30);
            MetodosGenericos.esperarPaginaCargada();
        } catch (Exception e) {
            log.error("Error al realizar logout", e);
            fail("No se pudo realizar logout.");
        }
    }
}

package pages.OpenCart.Product;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.MetodosGenericos;

import static org.junit.Assert.fail;

public class OpenCartProductPage {

    private static final Logger log = LoggerFactory.getLogger(OpenCartProductPage.class);

    public OpenCartProductPage() {
    }

    public String capturarPrecioEnVistaDetalle(String nombreProducto) {
        try {
            MetodosGenericos.esperarPaginaCargada();
            By xpathPrecio = By.xpath("//h1[normalize-space()='" + nombreProducto + "']/following::h2[1]");
            WebElement precioElement = MetodosGenericos.crearElemento(xpathPrecio);
            MetodosGenericos.visualizarObjeto(precioElement, 30);
            return MetodosGenericos.accionGetText(precioElement).trim();
        } catch (Exception e) {
            log.error("Error al capturar precio del producto {}", nombreProducto, e);
            fail("No se pudo capturar el precio del producto en la vista detalle.");
            return null;
        }
    }
}

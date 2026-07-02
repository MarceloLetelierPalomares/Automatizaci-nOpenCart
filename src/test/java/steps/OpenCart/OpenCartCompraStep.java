package steps.OpenCart;

import com.google.gson.JsonObject;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.OpenCart.Cart.OpenCartCartPage;
import pages.OpenCart.Checkout.OpenCartCheckoutPage;
import pages.OpenCart.Home.OpenCartHomePage;
import pages.OpenCart.Product.OpenCartProductPage;
import util.OpenCartDataReader;
import util.OpenCartTestContext;

import java.io.IOException;

public class OpenCartCompraStep {

    private final OpenCartHomePage homePage = new OpenCartHomePage();
    private final OpenCartCartPage cartPage = new OpenCartCartPage();
    private final OpenCartCheckoutPage checkoutPage = new OpenCartCheckoutPage();
    private final OpenCartProductPage productPage = new OpenCartProductPage();

    private JsonObject checkoutData;

    @When("busco producto {string} con cantidad {int}")
    public void buscoProductoConCantidad(String producto, int cantidad) {
        OpenCartTestContext.setProductName(producto);
        OpenCartTestContext.setProductQuantity(cantidad);

        homePage.buscarYSeleccionarProducto(producto);
    }

    @And("capturo precio del producto antes de agregar al carrito")
    public void capturoPrecioDelProductoAntesDeAgregarAlCarrito() {
        String precio = productPage.capturarPrecioEnVistaDetalle(OpenCartTestContext.getProductName());
        OpenCartTestContext.setProductPrice(precio);
    }

    @And("agrego al carrito la cantidad indicada del producto")
    public void agregoAlCarritoLaCantidadIndicadaDelProducto() {
        cartPage.agregarAlCarritoConCantidad(OpenCartTestContext.getProductQuantity());
    }

    @And("abro carrito y valido producto agregado")
    public void abroCarritoYValidoProductoAgregado() {
        homePage.abrirDropdownCarrito();
        cartPage.irAViewCart();
        cartPage.validarProductoEnLista(OpenCartTestContext.getProductName());
    }

    @And("valido que el total en carrito coincide con el precio capturado")
    public void validoQueElTotalEnCarritoCoincideConElPrecioCapturado() {
        cartPage.validarTotalCoincideConPrecioCapturado(
                OpenCartTestContext.getProductName(),
                OpenCartTestContext.getProductPrice(),
                OpenCartTestContext.getProductQuantity()
        );
    }

    @And("inicio checkout como guest")
    public void inicioCheckoutComoGuest() {
        cartPage.clickCheckout();
        checkoutPage.seleccionarGuestCheckout();
        checkoutPage.clickContinueVisible();
    }

    @And("completo formulario datos de pago {string}")
    public void completoFormularioDatosDePago(String perfilPago) throws IOException {
        checkoutData = OpenCartDataReader.getDataset(perfilPago);
        checkoutPage.completarFormularioPago(
                checkoutData.get("firstName").getAsString(),
                checkoutData.get("lastName").getAsString(),
                checkoutData.get("email").getAsString(),
                checkoutData.get("telephone").getAsString(),
                checkoutData.get("company").getAsString(),
                checkoutData.get("address").getAsString(),
                checkoutData.get("city").getAsString(),
                checkoutData.get("postCode").getAsString(),
                checkoutData.get("country").getAsString(),
                checkoutData.get("region").getAsString()
        );
        checkoutPage.clickContinueVisible();
        checkoutPage.agregarComentario(checkoutData.get("comment").getAsString());
        checkoutPage.continuarDespuesDeComentarioYAceptarTerminos();
    }

    @And("confirmo orden guest checkout")
    public void confirmoOrdenGuestCheckout() {
        checkoutPage.confirmarOrden();
    }

    @Then("valido que la orden fue confirmada exitosamente")
    public void validoQueLaOrdenFueConfirmadaExitosamente() {
        checkoutPage.validarOrdenConfirmadaExitosa();
    }
}

package steps.OpenCart;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import pages.OpenCart.Cart.OpenCartCartPage;
import pages.OpenCart.Checkout.OpenCartCheckoutPage;
import pages.OpenCart.Home.OpenCartHomePage;
import pages.OpenCart.WishList.OpenCartWishListPage;
import util.OpenCartTestContext;

public class OpenCartWishListStep {

    private final OpenCartHomePage homePage = new OpenCartHomePage();
    private final OpenCartWishListPage wishListPage = new OpenCartWishListPage();
    private final OpenCartCartPage cartPage = new OpenCartCartPage();
    private final OpenCartCheckoutPage checkoutPage = new OpenCartCheckoutPage();

    @Before("@WishList")
    public void limpiarProductosWishListEnContexto() {
        OpenCartTestContext.clearWishlistProducts();
    }

    @And("busco y agrego {string} a la wish list")
    public void buscoYAgregoALaWishList(String producto) {
        homePage.buscarYSeleccionarProducto(producto);
        wishListPage.agregarProductoActualAWishList();
        OpenCartTestContext.addWishlistProduct(producto);
    }

    @And("abro mi wish list")
    public void abroMiWishList() {
        wishListPage.abrirWishList();
    }

    @And("valido productos en wish list")
    public void validoProductosEnWishList() {
        wishListPage.validarProductosEnWishList(OpenCartTestContext.getWishlistProducts());
    }

    @And("agrego productos de wish list al carrito")
    public void agregoProductosDeWishListAlCarrito() {
        wishListPage.agregarProductosDeWishListAlCarrito();
    }

    @And("elimino productos de wish list")
    public void eliminoProductosDeWishList() {
        wishListPage.eliminarProductosDeWishList();
    }

    @And("voy al shopping cart")
    public void voyAlShoppingCart() {
        homePage.irAShoppingCart();
    }

    @And("inicio checkout con usuario logeado")
    public void inicioCheckoutConUsuarioLogeado() {
        cartPage.clickCheckout();
    }

    @And("completo checkout logeado")
    public void completoCheckoutLogeado() {
        checkoutPage.completarCheckoutLogeado();
    }

    @And("confirmo orden checkout logeado")
    public void confirmoOrdenCheckoutLogeado() {
        checkoutPage.confirmarOrden();
    }
}

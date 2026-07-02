package pages.OpenCart.Cart;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenCartCartLocators {

    @FindBy(xpath = "//button[@id='button-cart']")
    WebElement btnAddToCart;

    @FindBy(xpath = "//input[@id='input-quantity']")
    WebElement inputQuantity;

    @FindBy(xpath = "//div[contains(@class,'alert-success')]")
    WebElement divAlertSuccess;

    @FindBy(xpath = "//a[contains(@href,'checkout/cart')]")
    WebElement lnkShoppingCart;

}

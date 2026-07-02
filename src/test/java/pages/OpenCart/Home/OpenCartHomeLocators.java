package pages.OpenCart.Home;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenCartHomeLocators {

    @FindBy(xpath = "//span[text()='My Account']")
    WebElement spnMyAccount;

    @FindBy(xpath = "//a[normalize-space()='Register']")
    WebElement lnkRegister;

    @FindBy(xpath = "//a[normalize-space()='Login']")
    WebElement lnkLogin;

    @FindBy(xpath = "//span[@id='cart-total']")
    WebElement spnCartTotal;

    @FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[contains(text(),'Logout')]")
    WebElement lnkLogout;
}

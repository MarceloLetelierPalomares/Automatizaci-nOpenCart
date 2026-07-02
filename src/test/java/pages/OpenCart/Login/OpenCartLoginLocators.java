package pages.OpenCart.Login;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenCartLoginLocators {

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement inputEmail;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement inputPassword;

    @FindBy(xpath = "//input[@value='Login']")
    WebElement btnLogin;
}

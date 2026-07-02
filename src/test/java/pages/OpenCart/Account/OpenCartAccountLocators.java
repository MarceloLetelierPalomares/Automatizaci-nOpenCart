package pages.OpenCart.Account;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenCartAccountLocators {

    @FindBy(xpath = "//a[contains(@href,'route=account/edit')]")
    WebElement lnkEditAccount;

    @FindBy(xpath = "//*[@id='input-email']")
    WebElement inputEmail;
}

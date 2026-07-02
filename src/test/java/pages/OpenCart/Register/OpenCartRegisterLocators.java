package pages.OpenCart.Register;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenCartRegisterLocators {

    @FindBy(xpath = "//*[@id=\"input-firstname\"]")
    WebElement inputFirstName;

    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement inputLastName;

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement inputEmail;

    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement inputTelephone;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement inputPassword;

    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement inputConfirmPassword;

    @FindBy(xpath = "//input[@name='agree']")
    WebElement chkPrivacyPolicy;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;
}

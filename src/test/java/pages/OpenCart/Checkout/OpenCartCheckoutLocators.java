package pages.OpenCart.Checkout;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenCartCheckoutLocators {

    @FindBy(xpath = "//input[@value='guest']")
    WebElement rdoGuestCheckout;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;

    @FindBy(xpath = "//input[@id='input-payment-firstname']")
    WebElement inputPaymentFirstName;

    @FindBy(xpath = "//input[@id='input-payment-lastname']")
    WebElement inputPaymentLastName;

    @FindBy(xpath = "//input[@id='input-payment-email']")
    WebElement inputPaymentEmail;

    @FindBy(xpath = "//input[@id='input-payment-telephone']")
    WebElement inputPaymentTelephone;

    @FindBy(xpath = "//input[@id='input-payment-company']")
    WebElement inputPaymentCompany;

    @FindBy(xpath = "//input[@id='input-payment-address-1']")
    WebElement inputPaymentAddress;

    @FindBy(xpath = "//input[@id='input-payment-city']")
    WebElement inputPaymentCity;

    @FindBy(xpath = "//input[@id='input-payment-postcode']")
    WebElement inputPaymentPostCode;

    @FindBy(xpath = "//select[@id='input-payment-country']")
    WebElement ddlPaymentCountry;

    @FindBy(xpath = "//select[@id='input-payment-zone']")
    WebElement ddlPaymentZone;
}

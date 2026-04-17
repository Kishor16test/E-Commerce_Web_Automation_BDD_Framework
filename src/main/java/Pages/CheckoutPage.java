package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CheckoutPage {


    @FindBy(css=".title")
    private WebElement verifyCheckoutPage;

    @FindBy(xpath ="//button[@class='btn btn_action btn_medium checkout_button ']")
    private WebElement checkoutButton;

    @FindBy(css="#first-name")
    private WebElement firstName;

    @FindBy(css="#last-name")
    private WebElement lastName;

    @FindBy(css="#postal-code")
    private WebElement postalCode;

    @FindBy(css="#continue")
    private WebElement continueButton;

    @FindBy(xpath ="//span[text()='Checkout: Overview']")
    private WebElement Overview;


    private WebDriver driver;
    private Wait<WebDriver> wait;

    public CheckoutPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void VerifyCheckoutPage()
    {
        String actualText = verifyCheckoutPage.getText();
        Assert.assertEquals(actualText, "Checkout: Your Information");
        System.out.println("CheckoutPage:- "+actualText);
    }


    public void clickOnCheckout()
    {
        wait.until(ExpectedConditions.elementToBeClickable(this.checkoutButton));
        this.checkoutButton.click();
    }

    public void FillCheckoutDeatails(String fname, String lname, String postalcode)
    {
        wait.until(ExpectedConditions.visibilityOf(this.firstName));
        this.firstName.sendKeys(fname);

        wait.until(ExpectedConditions.visibilityOf(this.lastName));
        this.lastName.sendKeys(fname);

        wait.until(ExpectedConditions.visibilityOf(this.postalCode));
        this.postalCode.sendKeys(fname);

        wait.until(ExpectedConditions.elementToBeClickable(this.continueButton));
        this.continueButton.click();
    }

    public void ClickOnContinue()
    {
        wait.until(ExpectedConditions.elementToBeClickable(this.continueButton));
        this.continueButton.click();
    }

    public void verifyOverviewPage()
    {
        String actualText = Overview.getText();
        Assert.assertEquals(actualText, "Checkout: Overview");
        System.out.println("Overview:- "+actualText);
    }





}

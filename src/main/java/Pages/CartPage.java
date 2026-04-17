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

public class CartPage {

     @FindBy(css =".shopping_cart_link")
     private WebElement CartIcon;

    @FindBy(xpath ="//div[text()='Sauce Labs Backpack']")
    private WebElement CartItem1;


    private WebDriver driver;
    private Wait<WebDriver> wait;

    public CartPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickOnCartIcon()
    {
        wait.until(ExpectedConditions.elementToBeClickable(this.CartIcon));
        this.CartIcon.click();
    }

    public void verifyCartItems()
    {
        wait.until(ExpectedConditions.visibilityOf(this.CartItem1));
        String result1=CartItem1.getText();
        Assert.assertEquals(result1, "Sauce Labs Backpack");
        System.out.println("Item Dispalyed in Cart:- "+result1);

    }
}

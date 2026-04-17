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

public class ProductPage {

    @FindBy(xpath ="//span[text()='Products']")
    private WebElement Title;

    @FindBy(xpath ="//button[@name='add-to-cart-sauce-labs-backpack']")
    private WebElement AddItem;

    @FindBy(xpath ="//span[@data-test='shopping-cart-badge']")
    private WebElement Badge;

    private WebDriver driver;
    private Wait<WebDriver> wait;

    public ProductPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

        public void VerifyProductPage()
        {
            String actualText = Title.getText();
            Assert.assertEquals(actualText, "Products");
            System.out.println("ProductPage:- "+actualText);
        }

    public void AddItem1()
    {
        wait.until(ExpectedConditions.elementToBeClickable(this.AddItem));
        this.AddItem.click();
    }

    public void VerifyCartBadge()
    {
        String actualText = Badge.getText();
        Assert.assertEquals(actualText, "1");
        System.out.println("Badge:- "+actualText);
    }
}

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

public class OverviewPage {

    @FindBy(css ="#finish")
    private WebElement finishButton;

    @FindBy(xpath ="//h2[text()='Thank you for your order!']")
    private WebElement Confirmation;

    @FindBy(xpath ="//button[text()='Back Home']")
    private WebElement BackHomeButton;

    @FindBy(xpath ="//span[text()='Products']")
    private WebElement Productpage;


    private WebDriver driver;
    private Wait<WebDriver> wait;

    public OverviewPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    public void clickOnFinish()
    {
        wait.until(ExpectedConditions.elementToBeClickable(this.finishButton));
        this.finishButton.click();
    }

    public void verifyConfirmation()
    {
        String actualText = Confirmation.getText();
        Assert.assertEquals(actualText, "Thank you for your order!");
        System.out.println("Confirmation:- "+actualText);
    }

    public void clickOnBackHome()
    {
        wait.until(ExpectedConditions.elementToBeClickable(this.BackHomeButton));
        this.BackHomeButton.click();
    }

    public void VerifyProductPages()
    {
       String actualText = Productpage.getText();
       Assert.assertEquals(actualText, "Products");
       System.out.println("ProductPage:- "+actualText);
    }


}

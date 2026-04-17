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

public class LoginPage {

    @FindBy(xpath ="//div[text()='Swag Labs']")
    private WebElement Title;

    @FindBy(css="#user-name")
    private WebElement Username;

    @FindBy(css="#password")
    private WebElement Password;

    @FindBy(css="#login-button")
    private WebElement LoginButton;

    private WebDriver driver;
    private Wait<WebDriver> wait;

    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void VerifyLoginPage()
    {
        String actualText = Title.getText();
        Assert.assertEquals(actualText, "Swag Labs");
        System.out.println(Title);
    }

    public void EnterUserName(String user)
    {
        wait.until(ExpectedConditions.visibilityOf(this.Username));
        this.Username.sendKeys(user);
    }

    public void EnterPassword(String pass)
    {
        wait.until(ExpectedConditions.visibilityOf(this.Password));
        this.Password.sendKeys(pass);
    }

    public void ClickOnLogin()
    {
        wait.until(ExpectedConditions.elementToBeClickable(this.LoginButton));
        this.LoginButton.click();
    }

}

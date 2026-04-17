package Steps;

import LibraryFiles.DriverFactories;
import LibraryFiles.UtilityClass;
import Pages.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;

public class StepDefination extends DriverFactories {

    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private OverviewPage overviewPage;

    @Given("I am on the SauceDemo login page")
    public void i_am_on_the_sauce_demo_login_page() throws IOException {
        String urlValue = UtilityClass.getPFData("URL");
        DriverFactories.driver.get(urlValue);
        loginPage = new LoginPage(DriverFactories.driver);
        loginPage.VerifyLoginPage();
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String user, String pass)
    {
        loginPage.EnterUserName(user);
        loginPage.EnterPassword(pass);
    }

    @When("I click the login button")
    public void i_click_the_login_button()
    {
        loginPage.ClickOnLogin();
    }

    @Then("I should be redirected to the product page")
    public void i_should_be_redirected_to_the_product_page()
    {
        productPage=new ProductPage(DriverFactories.driver);
        productPage.VerifyProductPage();
    }

    @When("I add item at position {string} to the cart")
    public void i_add_item_at_position_to_the_cart(String string)
    {
         productPage.AddItem1();
    }

    @Then("the cart badge should show {string}")
    public void the_cart_badge_should_show(String string)
    {
        productPage.VerifyCartBadge();
    }

    @When("I click the cart icon")
    public void i_click_the_cart_icon()
    {
        cartPage=new CartPage(DriverFactories.driver);
        cartPage.clickOnCartIcon();
    }

    @Then("I should see {string} item in the cart")
    public void i_should_see_item_s_in_the_cart(String string)
    {
        cartPage.verifyCartItems();
    }

    @When("I click the Checkout button")
    public void i_click_the_checkout_button()
    {
        checkoutPage=new CheckoutPage(DriverFactories.driver);
        checkoutPage.VerifyCheckoutPage();
        checkoutPage.clickOnCheckout();
    }

    @When("I fill in checkout info with first name {string} last name {string} and postal code {string}")
    public void i_fill_in_checkout_info_with_first_name_last_name_and_postal_code(String fname, String lname, String postalcode)
    {
        checkoutPage.FillCheckoutDeatails(fname, lname, postalcode);
    }

    @Then("I should be on the checkout overview page")
    public void i_should_be_on_the_checkout_overview_page()
    {
        checkoutPage.ClickOnContinue();
        checkoutPage.verifyOverviewPage();
    }

    @When("I click Finish")
    public void i_click_finish()
    {
        overviewPage=new OverviewPage(DriverFactories.driver);
        overviewPage.clickOnFinish();
    }

    @Then("the confirmation message should contain {string}")
    public void the_confirmation_message_should_contain(String string)
    {
        overviewPage.verifyConfirmation();
    }

    @When("I click Back to Home")
    public void i_click_back_to_home()
    {
        overviewPage.clickOnBackHome();
    }

    @Then("I should be redirected to the product pages")
    public void i_should_be_back_on_the_product_pages()
    {
        overviewPage.VerifyProductPages();
    }
}

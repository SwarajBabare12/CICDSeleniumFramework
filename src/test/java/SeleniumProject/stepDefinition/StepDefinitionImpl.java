package SeleniumProject.stepDefinition;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import SeleniumProject.TestProperties.BaseTest;
import SeleniumProject.pageobjects.CartPage;
import SeleniumProject.pageobjects.CheckOutPage;
import SeleniumProject.pageobjects.ConfirmationPage;
import SeleniumProject.pageobjects.LandingPage;
import SeleniumProject.pageobjects.ProductCatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest {
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;
	
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage=launchApplication();
		
	}

	@Given ("^Logged in with username (.+) and password (.+)$")
	public void logged_in_with_username_and_password(String username, String password) {
		
		 productCatalogue= landingPage.loggingCred(username, password);
		
	}
	
	@When ("^I add product (.+) to cart$")
	public void i_add_product_productname_to_cart(String productName) throws InterruptedException
	{
		        //get productlist
				List<WebElement>products=productCatalogue.getProductList();
				//add product to cart
				productCatalogue.addProductToCart(productName);
	}
	
	@When ("^Checkout (.+) and submit the order")
	public void Checkout_productName_and_submit_the_order(String productName) {
		
		CartPage cartpage = productCatalogue.goToCartPage();
		Boolean match = cartpage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartpage.goToCheckOutPage();
		checkOutPage.selectCountry("india");
		confirmationPage = checkOutPage.submitOrder();
		
	}
	
	@Then ("{string} message is displayed on ConfirmationPage")
	public void Thanks_message_is_displayed_on_ConfirmationPage(String string) {
		
		String confirmationMessage = confirmationPage.getMessage();
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase(string));
		driver.close();
	}
	
	 
    @Then("^\"([^\"]*)\" message is displayed$")
    public void something_message_is_displayed(String strArg1) throws Throwable {
   
    	Assert.assertEquals(strArg1, landingPage.getErrorMessage());
    	driver.close();
    }
	
	}


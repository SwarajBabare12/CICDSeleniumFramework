package SeleniumProject.BaseTest;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import SeleniumProject.TestProperties.BaseTest;
import SeleniumProject.TestProperties.Retry;
import SeleniumProject.pageobjects.CartPage;
import SeleniumProject.pageobjects.ProductCatalogue;

public class ErrorValidationTest extends BaseTest {

	@Test(groups={"ErrorHandling"},retryAnalyzer = Retry.class)
	public void loginErrorValidation() throws IOException {
		landingPage.loggingCred("contactmea@gmail.com", "Swaraj@023");
		Assert.assertEquals("Incorrect email or password", landingPage.getErrorMessage());

	}
	
	@Test
	public void productErrorValidation() throws IOException, InterruptedException {
		
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue= landingPage.loggingCred("jaydas@gmail.com", "Jayhind@123");
		List<WebElement>products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartpage = productCatalogue.goToCartPage();
		Boolean match = cartpage.VerifyProductDisplay("ZARA COAT 33");
		
		Assert.assertFalse(match);

	}
	

}

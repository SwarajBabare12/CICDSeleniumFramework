package SeleniumProject.BaseTest;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SeleniumProject.TestProperties.BaseTest;
import SeleniumProject.pageobjects.CartPage;
import SeleniumProject.pageobjects.CheckOutPage;
import SeleniumProject.pageobjects.ConfirmationPage;
import SeleniumProject.pageobjects.LandingPage;
import SeleniumProject.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest{

	@Test (dataProvider="getData", groups= {"Purchase"})
	
	public void submitOrder(HashMap<String, String>inputs) throws IOException, InterruptedException {
		//String productName = "ZARA COAT 3";
		
		//insert username and Password
		ProductCatalogue productCatalogue= landingPage.loggingCred(inputs.get("email"), inputs.get("password"));
		//get productlist
		List<WebElement>products=productCatalogue.getProductList();
		//add product to cart
		productCatalogue.addProductToCart(inputs.get("product"));
		CartPage cartpage = productCatalogue.goToCartPage();
		Boolean match = cartpage.VerifyProductDisplay(inputs.get("product"));
		//List<WebElement>productInCart = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
		//Boolean match = productInCart.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		
		CheckOutPage checkOutPage = cartpage.goToCheckOutPage();
		checkOutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkOutPage.submitOrder();
		String confirmationMessage = confirmationPage.getMessage();
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("Thankyou for the order."));
		
	}
	
//	@DataProvider
	//public Object[] [] getData(){
		//return new Object[] [] {{"contactmea@gmail.com","Swaraj@123","ZARA COAT 3"}, {"jaydas@gmail.com","Jayhind@123","ADIDAS ORIGINAL"}} ;
		
	//}
	@DataProvider
	public Object[] [] getData() throws IOException{
	//	HashMap <String, String> map = new HashMap <String, String>();
		//map.put("email", "contactmea@gmail.com");
		//map.put("password", "Swaraj@123");
		//map.put("product", "ZARA COAT 3");
		
		//HashMap <String, String> map1 = new HashMap <String, String>();
		//map1.put("email", "jaydas@gmail.com");
		//map1.put("password", "Jayhind@123");
		//map1.put("product", "ADIDAS ORIGINAL");
		
		//System.getProperty("user.dir")+"\\src\\test\\java\\SeleniumProject\\data\\PurchaseOrder.json"
		
		List<HashMap<String,String>> data = getjsonContent(System.getProperty("user.dir")+"\\src\\test\\java\\SeleniumProject\\data\\PurchaseOrder.json");
		return new Object[] [] {{data.get(0)},{data.get(1)}};
	}
}
	

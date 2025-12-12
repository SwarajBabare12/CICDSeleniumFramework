package SeleniumProject.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumProject.AbstractComponents.AbstractComponents;

public class CheckOutPage extends AbstractComponents{

	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement country;
	
	 @FindBy(css=".action__submit")
	 WebElement submit;
	 
	 @FindBy(xpath="//button[contains(@class, 'ta-item')][2]")
	 WebElement selectCountry;
	 
	 public void selectCountry(String countryName) {
		 
		 Actions a = new Actions(driver);
		 a.sendKeys(country, countryName).build().perform();
		 waitForProductAppear(By.cssSelector(".ta-results"));
		 selectCountry.click();
		 
	 }
	
	 public ConfirmationPage submitOrder() {
		 
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		 js.executeScript("arguments[0].scrollIntoView(true);", submit);
		 waitForElementToClickable(submit);
		 submit.click();
		 return new ConfirmationPage(driver);
	 }
	

}

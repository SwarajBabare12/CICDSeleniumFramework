package SeleniumProject.TestProperties;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.v136.page.model.Screenshot;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import SeleniumProject.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	public WebDriver driver;
	public LandingPage landingPage;

	public WebDriver initializerDriver() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\main\\java\\SeleniumProject\\resources\\Global.properties");
		prop.load(fis);

		String broswerName = prop.getProperty("browser");

		if (broswerName.contains("chrome")) {

			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			if(broswerName.contains("headless")) {
				
				options.addArguments("headless");
			}
			
			driver = new ChromeDriver(options);
			driver.manage().window().setSize(new Dimension(1920, 1080));
			
			
		} else {
			System.out.println("use another broswer");
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;

	}
	
	  public List<HashMap<String, String>> getjsonContent(String filePath) throws IOException {
		  
			String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
			     
				 ObjectMapper mapper = new ObjectMapper();
				 List<HashMap<String , String>>data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String , String>>>(){});
				 return data;
			  
			  }
	  
	  
	  //ScreenShot Code 
	  
	  public String getScreenshot(String testCaseName, WebDriver driver ) throws IOException {
		  TakesScreenshot ts = (TakesScreenshot)driver;
		  File source = ts.getScreenshotAs(OutputType.FILE); 
		  File file = new File(System.getProperty("user.dir")+"//reports"+testCaseName+".png");
		  FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//reports"+testCaseName+".png";
		  
	  }
			  

	@BeforeMethod (alwaysRun= true)
	public LandingPage launchApplication() throws IOException {

		driver = initializerDriver();
		landingPage = new LandingPage(driver);
		landingPage.goTo("https://rahulshettyacademy.com/client");
		return landingPage;

	}

	@AfterMethod (alwaysRun= true)
	public void closeBrowser() {
		driver.close();
	}

}

package SeleniumProject.TestProperties;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import SeleniumProject.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener {
	String filepath;
	ExtentTest test;
	ExtentReports extent = ExtentReporterNG.getReportObject();
	ThreadLocal <ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	

	public void onTestStart(ITestResult result) {
		// not implemented

		test = extent.createTest(result.getMethod().getMethodName());
		
		//Making tests Thread safe 
		
		extentTest.set(test);

	}

	public void onTestSuccess(ITestResult result) {

		extentTest.get().log(Status.PASS, "Test Passed");

	}

	public void onTestFailure(ITestResult result) {
		// not implemented
		extentTest.get().fail(result.getThrowable());

		// Fetch driver details

		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {

			e.printStackTrace();
		}

		// Screenshot and attach in report
		try {
			filepath = getScreenshot(result.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());

	}

	public void onFinish(ITestContext context) {
		// not implemented
		extent.flush();
	}

}

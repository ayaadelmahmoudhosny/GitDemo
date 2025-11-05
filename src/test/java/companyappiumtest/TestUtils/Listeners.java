package companyappiumtest.TestUtils;

import org.testng.ITestListener;

import static companyappiumtest.TestUtils.AppiumBase.AFDesign;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import companyappiumtest.utils.AppiumUtils;
import io.appium.java_client.AppiumDriver;

public class Listeners extends AppiumUtils implements ITestListener{
	ExtentReports extent=AppiumBase.ConfigerReport();
	ExtentTest test;
	AppiumDriver driver;
	@Override
	 public void onTestStart(ITestResult result) {
	    // not implemented
		 test=AFDesign.createTest(result.getMethod().getMethodName());
	  }
	@Override
	 public void onTestSuccess(ITestResult result) {
	    // not implemented
		 test.log(Status.PASS, "Test passed");
	  }
	@Override
	 public void onTestFailure(ITestResult result) {
	    // not implemented
		 test.fail(result.getThrowable());
		 try {
			driver=(AppiumDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
			try {
				test.addScreenCaptureFromPath( GetScreenShot(result.getMethod().getMethodName(),driver ),result.getMethod().getMethodName());
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	  }
	@Override
	 public void onFinish(ITestContext context) {
	    // not implemented
		AFDesign.flush(); 
	  }
}

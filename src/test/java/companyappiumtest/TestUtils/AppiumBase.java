package companyappiumtest.TestUtils;

import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import com.aventstack.extentreports.ExtentReports;
import com.google.common.collect.ImmutableMap;

import companyappiumtest.pageObject.Android.FormPage;
import companyappiumtest.utils.AppiumUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumBase extends AppiumUtils{

	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	public FormPage formpage;
	static ExtentReports AFDesign;
	@Test
 
	@BeforeClass (alwaysRun=true)
	public void configuredriver() throws URISyntaxException, IOException{
		
				
//		UiAutomator2Options options = new UiAutomator2Options();
//		options.setDeviceName("Pixel_3_XL"); //emulator
//		options.setApp("//Users//ayaadel//Desktop//ApiDemos-debug.apk");	
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream("//Users//ayaadel//Desktop//eclipse-workspace//AppiumFrameworkDesign//src//main//java//companyappiumtest//resources//data.properties");
		prop.load(fis);
		
		//String IPAdress= System.getProperty("IPAddress")!=null ? System.getProperty("IPAddress") : prop.getProperty("IPAddress") //to get ip adress form maven -DIPAddress=
		service=startServer(prop.getProperty("IPAddress"),Integer.parseInt(prop.getProperty("port")));
		
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName(prop.getProperty("DeviceName")); // read from file
		options.setUdid("23ee5cf7"); // <-- The real device ID from `adb devices`
		options.setPlatformName("Android");
		options.setAutomationName("UiAutomator2");
		//options.setApp("//Users//ayaadel//Desktop//ApiDemos-debug.apk");
		options.setApp("//Users//ayaadel//Desktop//General-Store.apk");
		options.setCapability("noReset", true);
		options.setCapability("fullReset", false);
		options.setCapability("adbExecTimeout", 60000);
		//options.setCapability("chromedriver_autodownload", true);

		//options.setChromedriverExecutable("//Users//ayaadel//Downloads//chromedriver-mac-x64//chromedriver");
		
		driver = new AndroidDriver(service.getUrl(), options);//new URI("http://127.0.0.1:4723").toURL()
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		formpage=new FormPage(driver);
	
		
		//Configure report
		
		
	}
	@BeforeClass(alwaysRun=true)
	public static ExtentReports ConfigerReport()
	{
		//String path=System.getProperty("user.dir"+"//reports//firstreport.html");
		ExtentSparkReporter reporter=new ExtentSparkReporter("//Users//ayaadel//Desktop//firstreport.html");
		reporter.config().setReportName("Automation Test Result");
		reporter.config().setDocumentTitle("Cart Store Automation Test Result");
		
		AFDesign= new ExtentReports();
		AFDesign.attachReporter(reporter);
		AFDesign.setSystemInfo("Tester", "Aya");
		return AFDesign;
	}
	
	public void DragandDropAction(WebElement element,int x,int y)
	{
		((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement) element).getId(),
			    "endX", x,
			    "endY", y
			));
	}
	
	
	public void SwipeAction(WebElement Image, String dir)
	{
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
				   "elementId",((RemoteWebElement) Image).getId(),
				    "direction", dir,
				    "percent", 0.75
				));
	}
	
	public void LongPressAction(WebElement element) {
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement) element).getId(),"duration",2000));
	}
	
	public void ScrollByName(String elementName)
	{

		driver.findElement(AppiumBy.androidUIAutomator(
			    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
			    	    + "new UiSelector().text(\"" + elementName + "\"));"));
	}
	
	public void ScrollAction() {
		boolean canScrollMore ;
		do 
		{
	 canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
		    "left", 100, "top", 100, "width", 200, "height", 200,
		    "direction", "down",
		    "percent", 3.0
		));
	}while(canScrollMore);
	}
	
	@AfterClass (alwaysRun=true)
	public void tearDown() {
		driver.quit();
		service.stop();
	}
	
}
